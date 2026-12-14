package com.amazon.maps.visual.model;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import com.amazon.location.model.geofence.LatLng;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Polyline.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u001d\u001a\u00020\u001eH&R&\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u00038'@fX¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u00020\u0015X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00152\b\b\u0001\u0010\u0002\u001a\u00020\u0015@fX¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/Polyline;", "", "value", "", "color", "getColor", "()I", "setColor", "(I)V", "id", "", "getId", "()Ljava/lang/String;", "points", "", "Lcom/amazon/location/model/geofence/LatLng;", "getPoints", "()Ljava/util/List;", "setPoints", "(Ljava/util/List;)V", "width", "", "getWidth", "()D", "setWidth", "(D)V", "alpha", "getAlpha", "setAlpha", "remove", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Polyline {
    double getAlpha();

    @ColorInt
    int getColor();

    String getId();

    List<LatLng> getPoints();

    double getWidth();

    void remove();

    void setAlpha(@FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true) double d2);

    void setColor(@ColorInt int i2);

    void setPoints(List<LatLng> list);

    void setWidth(double d2);
}
