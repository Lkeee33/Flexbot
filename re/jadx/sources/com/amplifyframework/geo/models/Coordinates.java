package com.amplifyframework.geo.models;

import androidx.core.util.ObjectsCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class Coordinates implements Geometry {
    private double latitude;
    private double longitude;

    public Coordinates() {
        this(0.0d, 0.0d);
    }

    public Coordinates(double d2, double d3) {
        this.latitude = d2;
        this.longitude = d3;
    }

    public double centralAngle(Coordinates coordinates) {
        double radians = Math.toRadians(this.latitude - coordinates.latitude);
        double radians2 = Math.toRadians(this.longitude - coordinates.longitude);
        double d2 = radians / 2.0d;
        double d3 = radians2 / 2.0d;
        double dCos = (Math.cos(Math.toRadians(coordinates.latitude)) * Math.cos(Math.toRadians(this.latitude)) * Math.sin(d3) * Math.sin(d3)) + (Math.sin(d2) * Math.sin(d2));
        return Math.atan2(Math.sqrt(dCos), Math.sqrt(1.0d - dCos)) * 2.0d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Coordinates.class == obj.getClass()) {
            Coordinates coordinates = (Coordinates) obj;
            if (ObjectsCompat.equals(Double.valueOf(this.latitude), Double.valueOf(coordinates.latitude)) && ObjectsCompat.equals(Double.valueOf(this.longitude), Double.valueOf(coordinates.longitude))) {
                return true;
            }
        }
        return false;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Double.valueOf(this.latitude), Double.valueOf(this.longitude));
    }

    public void setLatitude(double d2) {
        this.latitude = d2;
    }

    public void setLongitude(double d2) {
        this.longitude = d2;
    }

    public String toString() {
        return "Coordinates{latitude=" + this.latitude + ", longitude=" + this.longitude + AbstractJsonLexerKt.END_OBJ;
    }
}
