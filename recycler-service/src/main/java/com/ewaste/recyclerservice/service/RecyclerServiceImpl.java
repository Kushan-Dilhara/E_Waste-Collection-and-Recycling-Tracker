package com.ewaste.recyclerservice.service;

import com.ewaste.recyclerservice.client.DeviceClient;
import com.ewaste.recyclerservice.client.DeviceDTO;
import com.ewaste.recyclerservice.dto.RecyclerRequest;
import com.ewaste.recyclerservice.dto.RecyclerResponse;
import com.ewaste.recyclerservice.exception.BusinessRuleException;
import com.ewaste.recyclerservice.exception.DuplicateResourceException;
import com.ewaste.recyclerservice.exception.ResourceNotFoundException;
import com.ewaste.recyclerservice.model.DeviceType;
import com.ewaste.recyclerservice.model.Recycler;
import com.ewaste.recyclerservice.repository.RecyclerRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Recycler Registry
@Service
@Transactional
public class RecyclerServiceImpl implements RecyclerService {

    private final RecyclerRepository recyclerRepository;

    // Section 4: Device Acceptance
    private final DeviceClient deviceClient;

    public RecyclerServiceImpl(RecyclerRepository recyclerRepository, DeviceClient deviceClient) {
        this.recyclerRepository = recyclerRepository;
        this.deviceClient = deviceClient;
    }

    @Override
    public RecyclerResponse createRecycler(RecyclerRequest request) {
        String licence = normaliseLicence(request.licenceNumber());
        if (recyclerRepository.existsByLicenceNumber(licence)) {
            throw new DuplicateResourceException("A recycler with licence " + licence + " already exists");
        }

        Recycler recycler = new Recycler(
                request.name(),
                licence,
                request.licenceExpiryDate(),
                request.city(),
                request.address(),
                request.acceptedTypes(),
                request.dailyCapacityKg());

        return RecyclerResponse.from(recyclerRepository.save(recycler));
    }

    @Override
    @Transactional(readOnly = true)
    public RecyclerResponse getRecyclerById(Long id) {
        return RecyclerResponse.from(findRecyclerOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecyclerResponse> getRecyclers(DeviceType accepts, String city) {
        boolean hasCity = city != null && !city.isBlank();

        List<Recycler> recyclers;
        if (accepts != null) {
            recyclers = recyclerRepository.findAccepting(accepts);
            if (hasCity) {
                recyclers = recyclers.stream()
                        .filter(r -> r.getCity().equalsIgnoreCase(city.trim()))
                        .toList();
            }
        } else if (hasCity) {
            recyclers = recyclerRepository.findByCityIgnoreCase(city.trim());
        } else {
            recyclers = recyclerRepository.findAll();
        }

        return recyclers.stream().map(RecyclerResponse::from).toList();
    }

    @Override
    public RecyclerResponse updateRecycler(Long id, RecyclerRequest request) {
        Recycler recycler = findRecyclerOrThrow(id);

        String licence = normaliseLicence(request.licenceNumber());
        if (recyclerRepository.existsByLicenceNumberAndIdNot(licence, id)) {
            throw new DuplicateResourceException("Another recycler already uses licence " + licence);
        }

        recycler.updateDetails(
                request.name(),
                licence,
                request.licenceExpiryDate(),
                request.city(),
                request.address(),
                request.acceptedTypes(),
                request.dailyCapacityKg());

        return RecyclerResponse.from(recyclerRepository.saveAndFlush(recycler));
    }

    @Override
    public void deleteRecycler(Long id) {
        Recycler recycler = findRecyclerOrThrow(id);
        recyclerRepository.delete(recycler);
    }

    // Section 3: Capacity Control
    @Override
    public RecyclerResponse addLoad(Long id, double weightKg) {
        if (weightKg <= 0) {
            throw new BusinessRuleException("Weight must be greater than 0 kg");
        }

        Recycler recycler = findRecyclerOrThrow(id);

        if (weightKg > recycler.getRemainingCapacityKg()) {
            throw new BusinessRuleException("Recycler " + id + " cannot take " + weightKg + " kg. Only "
                    + recycler.getRemainingCapacityKg() + " kg of its " + recycler.getDailyCapacityKg()
                    + " kg daily capacity is left");
        }

        recycler.addLoad(weightKg);
        return RecyclerResponse.from(recyclerRepository.saveAndFlush(recycler));
    }

    // Section 4: Device Acceptance
    @Override
    public RecyclerResponse acceptDevice(Long id, Long deviceId) {
        Recycler recycler = findRecyclerOrThrow(id);

        DeviceDTO device;
        try {
            device = deviceClient.getDeviceById(deviceId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException("Device", deviceId);
        }

        if (!recycler.getAcceptedTypes().contains(device.deviceType())) {
            throw new BusinessRuleException("Recycler " + id + " does not accept "
                    + device.deviceType() + " devices");
        }

        return addLoad(id, device.weightKg());
    }

    private Recycler findRecyclerOrThrow(Long id) {
        return recyclerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recycler", id));
    }

    private String normaliseLicence(String licenceNumber) {
        return licenceNumber.trim().toUpperCase();
    }
}
