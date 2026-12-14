package com.ewaste.recyclerservice.service;

import com.ewaste.recyclerservice.dto.RecyclerRequest;
import com.ewaste.recyclerservice.dto.RecyclerResponse;
import com.ewaste.recyclerservice.exception.BusinessRuleException;
import com.ewaste.recyclerservice.exception.DuplicateResourceException;
import com.ewaste.recyclerservice.exception.ResourceNotFoundException;
import com.ewaste.recyclerservice.model.DeviceType;
import com.ewaste.recyclerservice.model.Recycler;
import com.ewaste.recyclerservice.repository.RecyclerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Section 1: Recycler Registry
@Service
@Transactional
public class RecyclerServiceImpl implements RecyclerService {

    private final RecyclerRepository recyclerRepository;

    public RecyclerServiceImpl(RecyclerRepository recyclerRepository) {
        this.recyclerRepository = recyclerRepository;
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

    private Recycler findRecyclerOrThrow(Long id) {
        return recyclerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recycler", id));
    }

    private String normaliseLicence(String licenceNumber) {
        return licenceNumber.trim().toUpperCase();
    }
}
