package com.hld.Ad_Click_Aggregation_System.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hld.Ad_Click_Aggregation_System.controller.AdClickController;
import com.hld.Ad_Click_Aggregation_System.dto.AdClickEventDto;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AdClickConsumer {

    private final StringRedisTemplate redisTemplate;
    private  final ObjectMapper objectMapper;

    public AdClickConsumer(StringRedisTemplate redisTemplate,
                           ObjectMapper objectMapper){
        this.objectMapper = objectMapper;
        this.redisTemplate = redisTemplate;
    }

    @KafkaListener(topics = "ad-clicks")
    public void getAdClickEvent(String message){

        try{
            AdClickEventDto event = objectMapper.readValue(message,
                    AdClickEventDto.class);

            String redisKey = String.format("clicks:ad:%d:region:%s",
                    event.getAdId(), event.getRegion());
            redisTemplate.opsForValue().increment(redisKey);
        } catch (Exception e){
            throw new RuntimeException("Error serializing event", e);
        }
    }
}
