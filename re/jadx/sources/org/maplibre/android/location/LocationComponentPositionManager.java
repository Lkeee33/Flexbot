package org.maplibre.android.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.maplibre.android.maps.Style;
import org.maplibre.android.style.layers.Layer;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationComponentPositionManager {
    public boolean bearingOnTop;

    @Nullable
    public String layerAbove;

    @Nullable
    public String layerBelow;

    @NonNull
    public final Style style;

    public LocationComponentPositionManager(@NonNull Style style, @Nullable String str, @Nullable String str2, Boolean bool) {
        this.style = style;
        this.layerAbove = str;
        this.layerBelow = str2;
        this.bearingOnTop = bool.booleanValue();
    }

    public final void addLayerToMap(@NonNull Layer layer) {
        String str = this.layerAbove;
        Style style = this.style;
        if (str != null) {
            style.addLayerAbove(layer, str);
            return;
        }
        String str2 = this.layerBelow;
        if (str2 != null) {
            style.addLayerBelow(layer, str2);
        } else {
            style.addLayer(layer);
        }
    }
}
