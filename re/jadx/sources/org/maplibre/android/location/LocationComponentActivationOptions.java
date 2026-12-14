package org.maplibre.android.location;

import android.content.Context;
import androidx.annotation.NonNull;
import org.maplibre.android.location.engine.LocationEngine;
import org.maplibre.android.maps.Style;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationComponentActivationOptions {

    public static class Builder {
        public final Context context;
        public LocationComponentOptions locationComponentOptions;
        public LocationEngine locationEngine;
        public final Style style;
        public boolean useSpecializedLocationLayer = false;

        public Builder(@NonNull Context context, @NonNull Style style) {
            this.context = context;
            this.style = style;
        }
    }

    @NonNull
    public static Builder builder(@NonNull Context context, @NonNull Style style) {
        return new Builder(context, style);
    }
}
