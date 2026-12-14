package com.amazon.location.interfaces.mock;

import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationSystemStatusEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J@\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/location/interfaces/mock/LocationSystemStatusEvent;", "", "mockStatus", "Lcom/amazon/location/interfaces/mock/MockStatus;", "lastGPSUpdate", "", "lastGNSSStatus", "Lcom/amazon/location/interfaces/mock/GnssSystemStatus;", MAPWebViewEventHelper.KEY_ERRORS, "", "Lcom/amazon/location/interfaces/mock/LocationSystemStatusError;", "<init>", "(Lcom/amazon/location/interfaces/mock/MockStatus;Ljava/lang/Long;Lcom/amazon/location/interfaces/mock/GnssSystemStatus;Ljava/util/Set;)V", "getMockStatus", "()Lcom/amazon/location/interfaces/mock/MockStatus;", "getLastGPSUpdate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastGNSSStatus", "()Lcom/amazon/location/interfaces/mock/GnssSystemStatus;", "getErrors", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/location/interfaces/mock/MockStatus;Ljava/lang/Long;Lcom/amazon/location/interfaces/mock/GnssSystemStatus;Ljava/util/Set;)Lcom/amazon/location/interfaces/mock/LocationSystemStatusEvent;", "equals", "", "other", "hashCode", "", "toString", "", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationSystemStatusEvent {
    private final Set<LocationSystemStatusError> errors;
    private final GnssSystemStatus lastGNSSStatus;
    private final Long lastGPSUpdate;
    private final MockStatus mockStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public LocationSystemStatusEvent(MockStatus mockStatus, Long l2, GnssSystemStatus gnssSystemStatus, Set<? extends LocationSystemStatusError> errors) {
        Intrinsics.checkNotNullParameter(mockStatus, "mockStatus");
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.mockStatus = mockStatus;
        this.lastGPSUpdate = l2;
        this.lastGNSSStatus = gnssSystemStatus;
        this.errors = errors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocationSystemStatusEvent copy$default(LocationSystemStatusEvent locationSystemStatusEvent, MockStatus mockStatus, Long l2, GnssSystemStatus gnssSystemStatus, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mockStatus = locationSystemStatusEvent.mockStatus;
        }
        if ((i2 & 2) != 0) {
            l2 = locationSystemStatusEvent.lastGPSUpdate;
        }
        if ((i2 & 4) != 0) {
            gnssSystemStatus = locationSystemStatusEvent.lastGNSSStatus;
        }
        if ((i2 & 8) != 0) {
            set = locationSystemStatusEvent.errors;
        }
        return locationSystemStatusEvent.copy(mockStatus, l2, gnssSystemStatus, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MockStatus getMockStatus() {
        return this.mockStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getLastGPSUpdate() {
        return this.lastGPSUpdate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GnssSystemStatus getLastGNSSStatus() {
        return this.lastGNSSStatus;
    }

    public final Set<LocationSystemStatusError> component4() {
        return this.errors;
    }

    public final LocationSystemStatusEvent copy(MockStatus mockStatus, Long lastGPSUpdate, GnssSystemStatus lastGNSSStatus, Set<? extends LocationSystemStatusError> errors) {
        Intrinsics.checkNotNullParameter(mockStatus, "mockStatus");
        Intrinsics.checkNotNullParameter(errors, "errors");
        return new LocationSystemStatusEvent(mockStatus, lastGPSUpdate, lastGNSSStatus, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationSystemStatusEvent)) {
            return false;
        }
        LocationSystemStatusEvent locationSystemStatusEvent = (LocationSystemStatusEvent) other;
        return this.mockStatus == locationSystemStatusEvent.mockStatus && Intrinsics.areEqual(this.lastGPSUpdate, locationSystemStatusEvent.lastGPSUpdate) && Intrinsics.areEqual(this.lastGNSSStatus, locationSystemStatusEvent.lastGNSSStatus) && Intrinsics.areEqual(this.errors, locationSystemStatusEvent.errors);
    }

    public final Set<LocationSystemStatusError> getErrors() {
        return this.errors;
    }

    public final GnssSystemStatus getLastGNSSStatus() {
        return this.lastGNSSStatus;
    }

    public final Long getLastGPSUpdate() {
        return this.lastGPSUpdate;
    }

    public final MockStatus getMockStatus() {
        return this.mockStatus;
    }

    public int hashCode() {
        int iHashCode = this.mockStatus.hashCode() * 31;
        Long l2 = this.lastGPSUpdate;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        GnssSystemStatus gnssSystemStatus = this.lastGNSSStatus;
        return this.errors.hashCode() + ((iHashCode2 + (gnssSystemStatus != null ? gnssSystemStatus.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "LocationSystemStatusEvent(mockStatus=" + this.mockStatus + ", lastGPSUpdate=" + this.lastGPSUpdate + ", lastGNSSStatus=" + this.lastGNSSStatus + ", errors=" + this.errors + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
