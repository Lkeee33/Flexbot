package com.amazon.nav.onroadevents;

import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OnRoadEventsError.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadEventsErrorType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NO_DATA_COVERAGE", "SNAPPING_FAILURE", "LOOKUP_FAILURE", "MISSING_VEHICLE_INFO", TripSafetyMetricConstants.TYPE_SAFETY_CUES, "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OnRoadEventsErrorType {
    NO_DATA_COVERAGE("noDataCoverage"),
    SNAPPING_FAILURE("snappingFailure"),
    LOOKUP_FAILURE("lookupFailure"),
    MISSING_VEHICLE_INFO("missingVehicleInfo"),
    SAFETY_CUES("safetyCues");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OnRoadEventsErrorType(String str) {
        this.value = str;
    }

    public static EnumEntries<OnRoadEventsErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
