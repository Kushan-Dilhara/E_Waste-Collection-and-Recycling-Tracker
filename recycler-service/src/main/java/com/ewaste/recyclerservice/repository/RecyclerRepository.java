package com.ewaste.recyclerservice.repository;

import com.ewaste.recyclerservice.model.DeviceType;
import com.ewaste.recyclerservice.model.Recycler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

// Section 1: Recycler Registry
@Repository
public interface RecyclerRepository extends JpaRepository<Recycler, Long> {

    boolean existsByLicenceNumber(String licenceNumber);

    boolean existsByLicenceNumberAndIdNot(String licenceNumber, Long id);

    List<Recycler> findByCityIgnoreCase(String city);

    @Query("SELECT DISTINCT r FROM Recycler r JOIN r.acceptedTypes t WHERE t = ?1")
    List<Recycler> findAccepting(DeviceType type);
}
