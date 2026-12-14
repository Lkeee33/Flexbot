package org.maplibre.android.location.engine;

import android.content.Intent;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationEngineResult {
    public final List<Location> locations;

    public LocationEngineResult(List<Location> list) {
        this.locations = Collections.unmodifiableList(list);
    }

    @NonNull
    public static LocationEngineResult create(@Nullable Location location) {
        ArrayList arrayList = new ArrayList();
        if (location != null) {
            arrayList.add(location);
        }
        return new LocationEngineResult(arrayList);
    }

    @NonNull
    public static LocationEngineResult create(@Nullable List<Location> list) {
        if (list == null) {
            return new LocationEngineResult(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.removeAll(Collections.singleton(null));
        return new LocationEngineResult(arrayList);
    }

    private static LocationEngineResult extractAndroidResult(Intent intent) {
        if (hasResult(intent)) {
            return create((Location) intent.getExtras().getParcelable("location"));
        }
        return null;
    }

    @Nullable
    public static LocationEngineResult extractResult(Intent intent) {
        return extractAndroidResult(intent);
    }

    private static boolean hasResult(Intent intent) {
        return intent != null && intent.hasExtra("location");
    }

    @Nullable
    public final Location getLastLocation() {
        List<Location> list = this.locations;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
