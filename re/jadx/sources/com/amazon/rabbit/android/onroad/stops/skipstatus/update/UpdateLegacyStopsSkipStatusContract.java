package com.amazon.rabbit.android.onroad.stops.skipstatus.update;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateLegacyStopsSkipStatusContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/skipstatus/update/UpdateLegacyStopsSkipStatusContract;", "", "stopId", "", "<init>", "(Ljava/lang/String;)V", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateLegacyStopsSkipStatusContract {
    private final String stopId;

    public UpdateLegacyStopsSkipStatusContract(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
    }

    public static /* synthetic */ UpdateLegacyStopsSkipStatusContract copy$default(UpdateLegacyStopsSkipStatusContract updateLegacyStopsSkipStatusContract, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = updateLegacyStopsSkipStatusContract.stopId;
        }
        return updateLegacyStopsSkipStatusContract.copy(str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final UpdateLegacyStopsSkipStatusContract copy(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new UpdateLegacyStopsSkipStatusContract(stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateLegacyStopsSkipStatusContract) && Intrinsics.areEqual(this.stopId, ((UpdateLegacyStopsSkipStatusContract) other).stopId);
    }

    public final String getStopId$RabbitAndroidOnRoad_release() {
        return this.stopId;
    }

    public int hashCode() {
        return this.stopId.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateLegacyStopsSkipStatusContract(stopId=", this.stopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
