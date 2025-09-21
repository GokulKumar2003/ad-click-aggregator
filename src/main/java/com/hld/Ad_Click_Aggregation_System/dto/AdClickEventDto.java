package com.hld.Ad_Click_Aggregation_System.dto;

public class AdClickEventDto {

    private Long adId;
    private String region;
    private Long timestamp;

    public Long getAdId() {
        return adId;
    }

    public void setAdId(Long adId) {
        this.adId = adId;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public AdClickEventDto() {
    }

    public AdClickEventDto(Long adId, String region, Long timestamp) {
        this.adId = adId;
        this.region = region;
        this.timestamp = timestamp;
    }
}
