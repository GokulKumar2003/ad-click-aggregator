package com.hld.Ad_Click_Aggregation_System.controller;

import com.hld.Ad_Click_Aggregation_System.service.AdClickProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("adClicks")
public class AdClickController {

    private final AdClickProducer adClickProducer;

    @Autowired
    public AdClickController(AdClickProducer adClickProducer){
        this.adClickProducer = adClickProducer;
    }

    @PostMapping("")
    public ResponseEntity<String> updateAdClick(@RequestParam Long adId,
                                                @RequestParam String region){

        adClickProducer.sendClickEvent(adId, region);
        return ResponseEntity.ok("Click registerd for adId: " + adId + " in " +
                "region: " + region);

    }
}
