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
public class LibraryInformationCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "library_id", nullable = false)
    private Library library;

    private String url;

    private Integer year;

    private Integer townPopulation;

    private Integer townUsers;

    private Integer townUsersUnder14;

    private Integer totalMembersCount;

    private Integer libraryUnits;

    private Integer newNonPeriodicLibraryUnits;

    private Integer newPeriodicLibraryUnits;

    private Integer borrowedBooks;

    private Integer borrowedEDocuments;

    private Integer borrowedOtherDocuments;

    private Integer visitsForHome;

    private Integer visitsChitalnya;

    private String internetAccess;

    private Integer computerAccessForUsers;

    private Integer compuserAccessForLibrarians;

    private Integer participationsInRegionalProjects;

    private Integer participationsInNationalEvents;

    private Integer participationsInInternationalEvents;

    private Integer employeesCount;

    private Integer employeesWithHigherEducation;

    private Integer employeesWithSchoolEducation;

    private Integer employeesParticipationInTrainingsCount;

    private String employeesParticipationInTrainings;

    //additional
    private String bulstat;

    private Integer regNumber;

    private Integer visitsOrganizedEvents;

    private Integer rejectedUsersSearchCount;

    private Integer culturalEventsCount;

    private Integer printersCount;

    private Integer devicesForPeopleWithDisabilitiesCount;
}
