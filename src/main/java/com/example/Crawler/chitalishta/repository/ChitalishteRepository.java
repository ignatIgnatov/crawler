package com.example.Crawler.chitalishta.repository;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChitalishteRepository extends JpaRepository<Chitalishte, Long> {
    Optional<Chitalishte> findByName(String name);

    Optional<Chitalishte> findByBulstat(String bulstat);
}
