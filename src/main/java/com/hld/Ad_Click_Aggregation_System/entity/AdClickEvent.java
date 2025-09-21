package com.hld.Ad_Click_Aggregation_System.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "ad-click-events")
public class AdClickEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @Column(nullable = false)
    private Long adId;

    private String region;

    @Column(nullable = false, updatable = false)
    private Instant timestamp;

}
