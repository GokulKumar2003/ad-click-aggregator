package com.hld.Ad_Click_Aggregation_System.service;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hld.Ad_Click_Aggregation_System.dto.AdClickEventDto;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AdClickProducer {

    private final String TOPIC = "ad-clicks";
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public AdClickProducer(KafkaTemplate<String, String> kafkaTemplate,
                           ObjectMapper objectMapper,
                           AdClickConsumer adClickConsumer){
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendClickEvent(Long adId, String region){
        AdClickEventDto adClickEventDto = new AdClickEventDto(adId, region,
                System.currentTimeMillis());
        try{
            String json = objectMapper.writeValueAsString(adClickEventDto);
            kafkaTemplate.send(TOPIC, adId.toString(), json);

        } catch(JsonProcessingException e){
            throw new RuntimeException("Error serializing event", e);
        }
    }

}
