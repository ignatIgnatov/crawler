package com.example.Crawler.chitalishta.map;

import com.example.Crawler.chitalishta.entity.InformationCard;
import jakarta.persistence.criteria.CriteriaBuilder.In;
import java.util.Map;

public class InformationCardMapper {
    public InformationCard toEntity(Map<String, String> map) {
        InformationCard informationCard = new InformationCard();
        for (Map.Entry<String, String> entry : map.entrySet()) {
//            if(entry.getKey().equals("Статус")){
//                informationCard.setStatus(entry.getValue());
//            } else if (entry.getKey().equals("Име на читалище")) {
//                chitalishte.setName(entry.getValue());
//            }
        }

        return informationCard;
    }
}
