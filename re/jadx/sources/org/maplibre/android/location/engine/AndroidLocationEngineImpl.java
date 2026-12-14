package org.maplibre.android.location.engine;

import android.content.Context;
import android.location.Criteria;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes21.dex */
public class AndroidLocationEngineImpl {
    private static final String TAG = "AndroidLocationEngine";
    public String currentProvider = "passive";
    public final LocationManager locationManager;

    public AndroidLocationEngineImpl(@NonNull Context context) {
        this.locationManager = (LocationManager) context.getSystemService("location");
    }

    @VisibleForTesting
    public static Criteria getCriteria(int i2) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(priorityToAccuracy(i2));
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(priorityToPowerRequirement(i2));
        return criteria;
    }

    private static int priorityToAccuracy(int i2) {
        return (i2 == 0 || i2 == 1) ? 1 : 2;
    }

    private static int priorityToPowerRequirement(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? 1 : 2;
        }
        return 3;
    }
}
