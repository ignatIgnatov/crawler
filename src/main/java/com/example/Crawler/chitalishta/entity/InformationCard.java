package com.example.Crawler.chitalishta.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table
public class InformationCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "chitalishte_id", nullable = false)
    private Chitalishte chitalishte;

    private int year;

    private int libraryActivity;

    private int nonmaterial;

    private int administrativePositions;

    private int employessWithHigherEducation;

    private int newEmployees;



    //TODO add more
}
