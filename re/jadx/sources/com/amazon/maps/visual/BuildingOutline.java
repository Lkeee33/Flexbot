package com.amazon.maps.visual;

import androidx.annotation.FloatRange;
import com.amazon.maps.visual.model.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BuildingOutline.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0012\u0010\u0016\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0015H&J\b\u0010\u0018\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/BuildingOutline;", "", "id", "", "getId", "()Ljava/lang/String;", "isOnMap", "", "()Z", "setOnMap", "(Z)V", "renderOutlineToMap", "", "map", "Lcom/amazon/maps/visual/model/Map;", "setFillColor", "color", "", "setStrokeColor", "setStrokeWidth", "width", "", "setAlpha", "alpha", "removeOutlineFromMap", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BuildingOutline {
    String getId();

    boolean isOnMap();

    void removeOutlineFromMap();

    void renderOutlineToMap(Map map);

    void setAlpha(@FloatRange(from = 0.0d, fromInclusive = true, to = 1.0d, toInclusive = true) double alpha);

    void setFillColor(int color);

    void setOnMap(boolean z2);

    void setStrokeColor(int color);

    void setStrokeWidth(double width);
}
