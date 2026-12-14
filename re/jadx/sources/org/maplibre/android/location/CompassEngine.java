package org.maplibre.android.location;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes21.dex */
public interface CompassEngine {
    void addCompassListener(@NonNull CompassListener compassListener);

    float getLastHeading();

    void removeCompassListener(@NonNull CompassListener compassListener);
}
