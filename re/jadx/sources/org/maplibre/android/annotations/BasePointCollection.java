package org.maplibre.android.annotations;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public abstract class BasePointCollection extends Annotation {

    @Keep
    private float alpha = 1.0f;

    @Keep
    private List<LatLng> points = new ArrayList();

    public final void addPoint(LatLng latLng) {
        this.points.add(latLng);
        update();
    }

    public final float getAlpha() {
        return this.alpha;
    }

    @NonNull
    public final ArrayList getPoints() {
        return new ArrayList(this.points);
    }

    public final void setAlpha(float f2) {
        this.alpha = f2;
        update();
    }

    public final void setPoints(@NonNull List<LatLng> list) {
        this.points = new ArrayList(list);
        update();
    }

    public abstract void update();
}
