package org.maplibre.android.location;

/* JADX INFO: loaded from: classes21.dex */
public final class MapLibreAnimatorProvider {
    private static MapLibreAnimatorProvider INSTANCE;

    private MapLibreAnimatorProvider() {
    }

    public static MapLibreAnimatorProvider getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new MapLibreAnimatorProvider();
        }
        return INSTANCE;
    }
}
