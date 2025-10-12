package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.Chitalishte;
import com.example.Crawler.chitalishta.entity.InformationCard;
import com.example.Crawler.chitalishta.repository.ChitalishteRepository;
import edu.uci.ics.crawler4j.crawler.WebCrawler;
import java.util.Map;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class InformationCardMapper {
    private final ChitalishteRepository chitalishteRepository;
    protected static final Logger logger = LoggerFactory.getLogger(WebCrawler.class);

    public InformationCard toEntity(Map<String, String> map) {
        InformationCard informationCard = new InformationCard();
        informationCard.setUrl(map.get("url"));
        informationCard.setBulstat(map.get("form[bulstat]"));
        if(map.get("form[bulstat]") != null && !map.get("form[bulstat]").isEmpty()) {
            Optional<Chitalishte> optionalChitalishte = chitalishteRepository.findByBulstat(map.get("form[bulstat]"));
            if(optionalChitalishte.isPresent()) {
                informationCard.setChitalishte(optionalChitalishte.get());
            }
        }

        try{
            informationCard.setYear(safeParseInt(map.get("form[year]")));
            informationCard.setTownPopulation(safeParseInt(map.get("form[teritory][person]")));
            informationCard.setTownUsers(safeParseInt(map.get("form[teritory][users]")));
            informationCard.setTotalMembersCount(safeParseInt(map.get("form[regusers]")));
            informationCard.setMembershipApplications(safeParseInt(map.get("form[regmolba]")));
            informationCard.setNewMembers(safeParseInt(map.get("form[regnew]")));
            informationCard.setRejectedMembers(safeParseInt(map.get("form[regrej]")));
            informationCard.setLibraryActivity(safeParseInt(map.get("form[main][biblioid]")));
            informationCard.setParticipationInLiveHumanTreasuresRegional(safeParseInt(map.get("form[main][treasure][regnum]")));
            informationCard.setParticipationInLiveHumanTreasuresNational(safeParseInt(map.get("form[main][treasure][nacnum]")));
            //Образователни дейности
            informationCard.setWorkshopsClubsArts(safeParseInt(map.get("form[main][activities][clubsnum]")));
            informationCard.setWorkshopsClubsArtsText(map.get("form[main][activities][clubs]"));
            informationCard.setLanguageCourses(safeParseInt(map.get("form[main][activities][langnum]")));
            informationCard.setLanguageCoursesText(map.get("form[main][activities][lang]"));
            informationCard.setKraeznanieClubs(safeParseInt(map.get("form[main][activities][krajnum]")));
            informationCard.setKraeznanieClubsText(map.get("form[main][activities][kraj]"));
            informationCard.setMuseumCollections(safeParseInt(map.get("form[main][activities][museumnum]")));
            informationCard.setMuseumCollectionsText(map.get("form[main][activities][museum]"));

            //Любителско творчество
            informationCard.setFolkloreFormations(safeParseInt(map.get("form[main][ltvorch][folknum]")));
            informationCard.setTheatreFormations(safeParseInt(map.get("form[main][ltvorch][theatrenum]")));
            informationCard.setDancingGroups(safeParseInt(map.get("form[main][ltvorch][dancenum]")));
            informationCard.setModernBallet(safeParseInt(map.get("form[main][ltvorch][balleynum]")));
            informationCard.setVocalGroups(safeParseInt(map.get("form[main][ltvorch][vocalnum]")));
            informationCard.setOtherClubs(safeParseInt(map.get("form[main][ltvorch][othernum]")));

            informationCard.setParticipationInEvents(safeParseInt(map.get("form[main][eventsnum]")));
            informationCard.setProjectsParticipationLeading(safeParseInt(map.get("form[main][newactivities][mainsum]")));
            informationCard.setProjectsParticipationPartner(safeParseInt(map.get("form[main][newactivities][partnersum]")));
            informationCard.setDisabilitiesAndVolunteers(safeParseInt(map.get("form[main][injurysum]")));
            informationCard.setOtherActivities(safeParseInt(map.get("form[main][othersum]")));

            informationCard.setSubsidiaryCount(safeParseDouble(map.get("form[org][subspeople]")));
            informationCard.setEmployeesCount(safeParseDouble(map.get("form[org][personal][all]")));
            informationCard.setEmployeesWithHigherEducation(safeParseInt(map.get("form[org][personal][hi]")));
            informationCard.setEmployeesSpecialized(safeParseInt(map.get("form[org][personal][spec]")));
            informationCard.setAdministrativePositions(safeParseInt(map.get("form[org][personal][adm]")));
            informationCard.setSupportingEmployees(safeParseInt(map.get("form[org][personal][other]")));
            informationCard.setParticipationInTrainings(safeParseInt(map.get("form[org][obuchenienum]")));
            informationCard.setSanctionsFor31And33(map.get("form[org][sanctions]"));

            informationCard.setEmail(map.get("form[email]"));
            informationCard.setWebpage(map.get("form[webpage]"));
            //TODO: hasPcAndInternetServices
        } catch (NumberFormatException e) {
            logger.error("NumberFormatException" + e);
        }

        return informationCard;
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

    private Double safeParseDouble(String number) {
        number = number.replace(',', '.');
        if(isNumeric(number)) {
            try {
                return Double.parseDouble(number);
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
