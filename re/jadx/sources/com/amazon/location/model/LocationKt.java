package com.amazon.location.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"isMockedLocation", "", "Landroid/location/Location;", "LocationAndroidModel_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocationKt {
    public static final boolean isMockedLocation(android.location.Location location) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        return location.isMock();
    }
}
