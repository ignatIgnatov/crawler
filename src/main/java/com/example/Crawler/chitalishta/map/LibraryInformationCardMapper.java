package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.Library;
import com.example.Crawler.chitalishta.entity.LibraryInformationCard;
import com.example.Crawler.chitalishta.repository.LibraryRepository;
import java.util.Map;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class LibraryInformationCardMapper {
    private final LibraryRepository libraryRepository;

    public LibraryInformationCard toEntity(Map<String, String> map){
        LibraryInformationCard libraryInformationCard = new LibraryInformationCard();
        libraryInformationCard.setBulstat(map.get("bulstat"));
        if(map.get("bulstat") != null && !map.get("bulstat").isEmpty()){
            Optional<Library> optionalLibrary = libraryRepository.findByBulstat(map.get("bulstat"));
            if(optionalLibrary.isPresent()) {
                libraryInformationCard.setLibrary(optionalLibrary.get());
            }
        }

        libraryInformationCard.setUrl(map.get("url"));
        libraryInformationCard.setYear(safeParseInt(map.get("year")));
        libraryInformationCard.setTownPopulation(safeParseInt(map.get("townPopulation")));
        libraryInformationCard.setTotalMembersCount(safeParseInt(map.get("totalMembersCount")));
        libraryInformationCard.setMembersUnder14(safeParseInt(map.get("membersUnder14")));
        libraryInformationCard.setLibraryUnits(safeParseInt(map.get("libraryUnits")));
        libraryInformationCard.setNewPeriodicLibraryUnits(safeParseInt(map.get("newPeriodicLibraryUnits")));
        libraryInformationCard.setNewNonPeriodicLibraryUnits(safeParseInt(map.get("newNonPeriodicLibraryUnits")));
        libraryInformationCard.setBorrowedBooks(safeParseInt(map.get("borrowedBooks")));
        libraryInformationCard.setBorrowedEDocuments(safeParseInt(map.get("borrowedEDocuments")));
        libraryInformationCard.setBorrowedOtherDocuments(safeParseInt(map.get("borrowedOtherDocuments")));
        libraryInformationCard.setVisitsForHome(safeParseInt(map.get("visitsForHome")));
        libraryInformationCard.setVisitsChitalnya(safeParseInt(map.get("visitsChitalnya")));
        libraryInformationCard.setInternetAccess(map.get("internetAccess"));
        libraryInformationCard.setComputerAccessForUsers(safeParseInt(map.get("computerAccessForUsers")));
        libraryInformationCard.setComputerAccessForLibrarians(safeParseInt(map.get("computerAccessForLibrarians")));
        libraryInformationCard.setParticipationsInRegionalProjects(safeParseInt(map.get("participationsInRegionalProjects")));
        libraryInformationCard.setParticipationsInNationalProjects(safeParseInt(map.get("participationsInNationalProjects")));
        libraryInformationCard.setParticipationsInInternationalProjects(safeParseInt(map.get("participationsInInternationalProjects")));
        libraryInformationCard.setEmployeesCount(safeParseInt(map.get("employeesCount")));
        libraryInformationCard.setEmployeesWithHigherEducation(safeParseInt(map.get("employeesWithHigherEducation")));
        libraryInformationCard.setEmployeesWithSchoolEducation(safeParseInt(map.get("employeesWithSchoolEducation")));
        libraryInformationCard.setEmployeesParticipationInTrainingsCount(safeParseInt(map.get("employeesParticipationInTrainingsCount")));
        libraryInformationCard.setEmployeesParticipationInTrainings(map.get("employeesParticipationInTrainings"));

        return libraryInformationCard;
    }

    private Integer safeParseInt(String number) {
        if(isNumeric(number)) {
            try {
                return Integer.parseInt(number);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    private static boolean isNumeric(String str){
        return str != null && str.matches("[0-9.]+");
    }
}
