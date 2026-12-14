package com.amazon.rabbit.android.shared.location;

import com.amazon.location.model.Location;

/* JADX INFO: loaded from: classes11.dex */
public interface LocationValidator {
    boolean hasValidAccuracyAndTimePeriod(Location location);

    boolean hasValidLatLng(Location location);
}
