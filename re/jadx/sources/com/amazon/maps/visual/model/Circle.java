package com.amazon.maps.visual.model;

import androidx.annotation.FloatRange;
import com.amazon.location.model.geofence.LatLng;
import com.honeywell.aidc.BarcodeReader;
import kotlin.Metadata;

/* JADX INFO: compiled from: Circle.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010%\u001a\u00020&H&R$\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u0003@fX¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u0018\u0010\u0018\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u0018\u0010\u001b\u001a\u00020\u001cX¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/Circle;", "", "value", "", "alpha", "getAlpha", "()D", "setAlpha", "(D)V", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Lcom/amazon/location/model/geofence/LatLng;", "getCenter", "()Lcom/amazon/location/model/geofence/LatLng;", "setCenter", "(Lcom/amazon/location/model/geofence/LatLng;)V", "fillColor", "", "getFillColor", "()I", "setFillColor", "(I)V", "radius", "getRadius", "setRadius", "strokeColor", "getStrokeColor", "setStrokeColor", "strokeWidth", "", "getStrokeWidth", "()F", "setStrokeWidth", "(F)V", "id", "", "getId", "()Ljava/lang/String;", "remove", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Circle {
    double getAlpha();

    LatLng getCenter();

    int getFillColor();

    String getId();

    double getRadius();

    int getStrokeColor();

    float getStrokeWidth();

    void remove();

    void setAlpha(@FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true) double d2);

    void setCenter(LatLng latLng);

    void setFillColor(int i2);

    void setRadius(double d2);

    void setStrokeColor(int i2);

    void setStrokeWidth(float f2);
}
