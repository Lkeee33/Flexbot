package org.maplibre.android.location;

/* JADX INFO: loaded from: classes21.dex */
public class MapLibreAnimatorSetProvider {
    private static MapLibreAnimatorSetProvider instance;

    private MapLibreAnimatorSetProvider() {
    }

    public static MapLibreAnimatorSetProvider getInstance() {
        if (instance == null) {
            instance = new MapLibreAnimatorSetProvider();
        }
        return instance;
    }
}
