package com.amazon.rabbit.android.lasthundredyards.shared.repository;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LastHundredYardsRepository.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/repository/GeofenceDataOptional;", "", "geofenceData", "Lcom/amazon/rabbit/android/lasthundredyards/shared/repository/GeofenceData;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/shared/repository/GeofenceData;)V", "isPresent", "", "()Z", "get", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceDataOptional {
    private final GeofenceData geofenceData;

    public GeofenceDataOptional(GeofenceData geofenceData) {
        this.geofenceData = geofenceData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final GeofenceData getGeofenceData() {
        return this.geofenceData;
    }

    public static /* synthetic */ GeofenceDataOptional copy$default(GeofenceDataOptional geofenceDataOptional, GeofenceData geofenceData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofenceData = geofenceDataOptional.geofenceData;
        }
        return geofenceDataOptional.copy(geofenceData);
    }

    public final GeofenceDataOptional copy(GeofenceData geofenceData) {
        return new GeofenceDataOptional(geofenceData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeofenceDataOptional) && Intrinsics.areEqual(this.geofenceData, ((GeofenceDataOptional) other).geofenceData);
    }

    public final GeofenceData get() {
        GeofenceData geofenceData = this.geofenceData;
        if (geofenceData != null) {
            return geofenceData;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public int hashCode() {
        GeofenceData geofenceData = this.geofenceData;
        if (geofenceData == null) {
            return 0;
        }
        return geofenceData.hashCode();
    }

    public final boolean isPresent() {
        return this.geofenceData != null;
    }

    public String toString() {
        return "GeofenceDataOptional(geofenceData=" + this.geofenceData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
