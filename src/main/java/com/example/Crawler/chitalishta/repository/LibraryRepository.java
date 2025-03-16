package com.example.Crawler.chitalishta.repository;

import com.example.Crawler.chitalishta.entity.Library;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<Library, Long> {
    Optional<Library> findByName(String name);

    Optional<Library> findByBulstat(String bulstat);
}
