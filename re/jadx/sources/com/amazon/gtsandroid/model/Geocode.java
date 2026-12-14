package com.amazon.gtsandroid.model;

/* JADX INFO: loaded from: classes24.dex */
public class Geocode {
    private final Double accuracy;
    private final Double latitude;
    private final Double longitude;

    public Geocode(Double d2, Double d3, Double d4) {
        this.latitude = d2;
        this.longitude = d3;
        this.accuracy = d4;
    }
}
