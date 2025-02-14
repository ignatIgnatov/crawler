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

    private int totalMembersCount;

    private int membershipApplications;

    private int newMembers;

    private int rejectedMembers;

    private int participationInLiveHumanTreasuresRegional;

    private int participationInLiveHumanTreasuresNational;

    private int workshopsClubsArts;

    private int languageCourses;

    private int kraeznanieClubs;

    private int museumCollections;

    private int folkloreFormations;

    private int theatreFormations;

    private int dancingGroups;

    private int modernBallet;

    private int vocalGroups;

    private int amateurArts;

    private int otherClubs;

    private boolean hasPcAndInternetServices;

    private int participationInEvents;

    private int projectsParticipationLeading;

    private int projectsParticipationPartner;

    private int disabilitiesAndVolunteers;

    private int otherActivities;

    private int subsidiaryCount;

    private int employeesCount;

    private int employessWithHigherEducation;

    private int employeesSpecialized;

    private int administrativePositions;

    private int supportingEmployees;

    private int participationInTrainings;

    private String sanctionsFor31And33;

    //additional
    private String bulstat;

    private int regNumber;

    private int townPopulation;

    private int townUsers;

    private int libraryActivity;
}
