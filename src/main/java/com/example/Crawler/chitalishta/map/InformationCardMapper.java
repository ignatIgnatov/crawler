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
        informationCard.setBulstat(map.get("form[bulstat]"));
        if(map.get("form[bulstat]") != null && !map.get("form[bulstat]").isEmpty()) {
            Optional<Chitalishte> optionalChitalishte = chitalishteRepository.findByBulstat(map.get("form[bulstat]"));
            if(optionalChitalishte.isPresent()) {
                informationCard.setChitalishte(optionalChitalishte.get());
            }
        }

        try{
            informationCard.setYear(Integer.parseInt(map.get("form[year]")));
            informationCard.setTownPopulation(Integer.parseInt(map.get("form[teritory][person]")));
            informationCard.setTownUsers(Integer.parseInt(map.get("form[teritory][users]")));
            informationCard.setTotalMembersCount(Integer.parseInt(map.get("form[regusers]")));
            informationCard.setMembershipApplications(Integer.parseInt(map.get("form[regmolba]")));
            informationCard.setNewMembers(Integer.parseInt(map.get("form[regnew]")));
            informationCard.setRejectedMembers(Integer.parseInt(map.get("form[regrej]")));
            informationCard.setLibraryActivity(Integer.parseInt(map.get("form[main][biblioid]")));
            informationCard.setParticipationInLiveHumanTreasuresRegional(Integer.parseInt(map.get("form[main][treasure][regnum]")));
            informationCard.setParticipationInLiveHumanTreasuresNational(Integer.parseInt(map.get("form[main][treasure][nacnum]")));
            informationCard.setWorkshopsClubsArts(Integer.parseInt(map.get("form[main][activities][clubsnum]")));

            informationCard.setWorkshopsClubsArts(Integer.parseInt(map.get("")));
            informationCard.setLanguageCourses(Integer.parseInt(map.get("form[main][activities][langnum]")));
            informationCard.setKraeznanieClubs(Integer.parseInt(map.get("form[main][activities][krajnum]")));
            informationCard.setMuseumCollections(Integer.parseInt(map.get("form[main][activities][museumnum]")));
            informationCard.setFolkloreFormations(Integer.parseInt(map.get("form[main][ltvorch][folknum]")));
            informationCard.setTheatreFormations(Integer.parseInt(map.get("form[main][ltvorch][theatrenum]")));
            informationCard.setDancingGroups(Integer.parseInt(map.get("form[main][ltvorch][dancenum]")));
            informationCard.setModernBallet(Integer.parseInt(map.get("form[main][ltvorch][balleynum]")));
            informationCard.setVocalGroups(Integer.parseInt(map.get("form[main][ltvorch][vocalnum]")));
            informationCard.setOtherClubs(Integer.parseInt(map.get("form[main][ltvorch][othernum]")));
            informationCard.setParticipationInEvents(Integer.parseInt(map.get("form[main][eventsnum]")));

            informationCard.setProjectsParticipationLeading(Integer.parseInt(map.get("form[main][newactivities][mainsum]")));
            informationCard.setProjectsParticipationPartner(Integer.parseInt(map.get("form[main][newactivities][partnersum]")));
            informationCard.setDisabilitiesAndVolunteers(Integer.parseInt(map.get("form[main][injurysum]")));
            informationCard.setOtherActivities(Integer.parseInt(map.get("form[main][othersum]")));
            informationCard.setSubsidiaryCount(Integer.parseInt(map.get("form[org][subspeople]")));
            informationCard.setEmployeesCount(Integer.parseInt(map.get("form[org][personal][all]")));
            informationCard.setEmployessWithHigherEducation(Integer.parseInt(map.get("form[org][personal][hi]")));
            informationCard.setEmployeesSpecialized(Integer.parseInt(map.get("form[org][personal][spec]")));
            informationCard.setAdministrativePositions(Integer.parseInt(map.get("form[org][personal][adm]")));
            informationCard.setSupportingEmployees(Integer.parseInt(map.get("form[org][personal][other]")));
            informationCard.setParticipationInTrainings(Integer.parseInt(map.get("form[org][obuchenienum]")));
            informationCard.setSanctionsFor31And33(map.get("form[org][sanctions]"));

            //TODO: hasPcAndInternetServices
        } catch (NumberFormatException e) {
            logger.error("NumberFormatException" + e);
        }

        return informationCard;
    }
}
