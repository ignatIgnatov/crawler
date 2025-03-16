package com.example.Crawler.chitalishta.repository;

import com.example.Crawler.chitalishta.entity.LibraryInformationCard;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryInformationCardRepository extends JpaRepository<LibraryInformationCard, Long> {
    Optional<LibraryInformationCard> findByBulstatAndYear(String bulstat, int year);
}
