package com.amplifyframework.geo.models;

import androidx.core.util.ObjectsCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class BoundingBox {
    private final double latitudeNE;
    private final double latitudeSW;
    private final double longitudeNE;
    private final double longitudeSW;

    public BoundingBox(double d2, double d3, double d4, double d5) {
        this.latitudeSW = d2;
        this.longitudeSW = d3;
        this.latitudeNE = d4;
        this.longitudeNE = d5;
    }

    public BoundingBox(Coordinates coordinates, Coordinates coordinates2) {
        this(coordinates.getLatitude(), coordinates.getLongitude(), coordinates2.getLatitude(), coordinates2.getLongitude());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BoundingBox.class == obj.getClass()) {
            BoundingBox boundingBox = (BoundingBox) obj;
            if (ObjectsCompat.equals(Double.valueOf(this.latitudeSW), Double.valueOf(boundingBox.latitudeSW)) && ObjectsCompat.equals(Double.valueOf(this.longitudeSW), Double.valueOf(boundingBox.longitudeSW)) && ObjectsCompat.equals(Double.valueOf(this.latitudeNE), Double.valueOf(boundingBox.latitudeNE)) && ObjectsCompat.equals(Double.valueOf(this.longitudeNE), Double.valueOf(boundingBox.longitudeNE))) {
                return true;
            }
        }
        return false;
    }

    public double getLatitudeNE() {
        return this.latitudeNE;
    }

    public double getLatitudeSW() {
        return this.latitudeSW;
    }

    public double getLongitudeNE() {
        return this.longitudeNE;
    }

    public double getLongitudeSW() {
        return this.longitudeSW;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Double.valueOf(this.latitudeSW), Double.valueOf(this.longitudeSW), Double.valueOf(this.latitudeNE), Double.valueOf(this.longitudeNE));
    }

    public String toString() {
        return "BoundingBox{latitudeSW=" + this.latitudeSW + ", longitudeSW=" + this.longitudeSW + ", latitudeNE=" + this.latitudeNE + ", longitudeNE=" + this.longitudeNE + AbstractJsonLexerKt.END_OBJ;
    }
}
