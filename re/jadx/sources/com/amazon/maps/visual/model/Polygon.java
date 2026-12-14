package com.amazon.maps.visual.model;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import com.amazon.location.model.geofence.LatLng;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Polygon.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010&\u001a\u00020'H&R$\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u0003@fX¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\t8'@fX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R&\u0010\u0019\u001a\u00020\t2\b\b\u0001\u0010\u0002\u001a\u00020\t8'@fX¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR\u0018\u0010\u001c\u001a\u00020\u001dX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/Polygon;", "", "value", "", "alpha", "getAlpha", "()D", "setAlpha", "(D)V", "", "fillColor", "getFillColor", "()I", "setFillColor", "(I)V", "holes", "", "Lcom/amazon/location/model/geofence/LatLng;", "getHoles", "()Ljava/util/List;", "setHoles", "(Ljava/util/List;)V", "points", "getPoints", "setPoints", "strokeColor", "getStrokeColor", "setStrokeColor", "strokeWidth", "", "getStrokeWidth", "()F", "setStrokeWidth", "(F)V", "id", "", "getId", "()Ljava/lang/String;", "remove", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Polygon {
    double getAlpha();

    @ColorInt
    int getFillColor();

    List<List<LatLng>> getHoles();

    String getId();

    List<LatLng> getPoints();

    @ColorInt
    int getStrokeColor();

    float getStrokeWidth();

    void remove();

    void setAlpha(@FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true) double d2);

    void setFillColor(@ColorInt int i2);

    void setHoles(List<? extends List<LatLng>> list);

    void setPoints(List<LatLng> list);

    void setStrokeColor(@ColorInt int i2);

    void setStrokeWidth(float f2);
}
