package com.example.Crawler.chitalishta.repository;

import com.example.Crawler.chitalishta.entity.InformationCard;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformationCardRepository extends JpaRepository<InformationCard, Long> {
    Optional<InformationCard> findByBulstatAndYear(String bulstat, int year);
}
