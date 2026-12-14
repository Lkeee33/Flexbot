package org.maplibre.geojson;

import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;
import org.maplibre.geojson.constants.GeoJsonConstants;
import org.maplibre.geojson.gson.BoundingBoxTypeAdapter;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public class BoundingBox implements Serializable {
    private final Point northeast;
    private final Point southwest;

    public BoundingBox(Point point, Point point2) {
        if (point == null) {
            throw new NullPointerException("Null southwest");
        }
        this.southwest = point;
        if (point2 == null) {
            throw new NullPointerException("Null northeast");
        }
        this.northeast = point2;
    }

    @Deprecated
    public static BoundingBox fromCoordinates(@FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d2, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d3, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d4, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d5) {
        return fromLngLats(d2, d3, d4, d5);
    }

    @Deprecated
    public static BoundingBox fromCoordinates(@FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d2, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d3, double d4, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d5, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d6, double d7) {
        return fromLngLats(d2, d3, d4, d5, d6, d7);
    }

    public static BoundingBox fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter());
        return (BoundingBox) gsonBuilder.create().fromJson(BoundingBox.class, str);
    }

    public static BoundingBox fromLngLats(@FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d2, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d3, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d4, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d5) {
        return new BoundingBox(Point.fromLngLat(d2, d3), Point.fromLngLat(d4, d5));
    }

    public static BoundingBox fromLngLats(@FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d2, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d3, double d4, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) double d5, @FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) double d6, double d7) {
        return new BoundingBox(Point.fromLngLat(d2, d3, d4), Point.fromLngLat(d5, d6, d7));
    }

    public static BoundingBox fromPoints(@NonNull Point point, @NonNull Point point2) {
        return new BoundingBox(point, point2);
    }

    public static TypeAdapter<BoundingBox> typeAdapter(Gson gson) {
        return new BoundingBoxTypeAdapter();
    }

    public final double east() {
        return northeast().longitude();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BoundingBox) {
            BoundingBox boundingBox = (BoundingBox) obj;
            if (this.southwest.equals(boundingBox.southwest()) && this.northeast.equals(boundingBox.northeast())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.northeast.hashCode() ^ ((this.southwest.hashCode() ^ 1000003) * 1000003);
    }

    public final double north() {
        return northeast().latitude();
    }

    @NonNull
    public Point northeast() {
        return this.northeast;
    }

    public final double south() {
        return southwest().latitude();
    }

    @NonNull
    public Point southwest() {
        return this.southwest;
    }

    public final String toJson() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter());
        return gsonBuilder.create().toJson(BoundingBox.class, this);
    }

    public String toString() {
        return "BoundingBox{southwest=" + this.southwest + ", northeast=" + this.northeast + VectorFormat.DEFAULT_SUFFIX;
    }

    public final double west() {
        return southwest().longitude();
    }
}
