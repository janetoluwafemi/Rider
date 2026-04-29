package org.example.rider.data.repositories;

import org.example.rider.data.models.Rider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RiderRepo extends JpaRepository<Rider, Long> {
    Optional<Rider> findRiderById(Long id);
    Optional<Rider> findRiderByEmail(String email);
}
