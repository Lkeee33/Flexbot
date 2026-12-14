package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.business.forwardnode.MMOTGateKt;
import com.amazon.rabbit.android.presentation.CheckInStateMachineStates;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: HostScreenTag.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/HostScreenTag;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "GEOFENCE_DETAIL_DRAWER", "ITINERARY_DETAIL_DRAWER", "ITINERARY_MAP", "NAVIGATION_DETAIL_DRAWER", "PRE_NAVIGATION_DETAIL_DRAWER", "WAYFINDING_OVERVIEW_DETAIL_DRAWER", "WAYFINDING_SCAN_DETAIL_DRAWER", "WAYFINDING_SELECTION_DETAIL_DRAWER", "WAYFINDING_GATHER_PACKAGES", "LHY_SCAN_PACKAGES", "GO_TO_LOCATION_DETAIL_DRAWER", "GO_TO_LOCATION", "MMOT_GATE", "NONE", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum HostScreenTag {
    GEOFENCE_DETAIL_DRAWER("geofence_detail_drawer"),
    ITINERARY_DETAIL_DRAWER("itinerary_detail_drawer"),
    ITINERARY_MAP("ItineraryMap"),
    NAVIGATION_DETAIL_DRAWER("navigation_detail_drawer"),
    PRE_NAVIGATION_DETAIL_DRAWER("pre_navigation_detail_drawer"),
    WAYFINDING_OVERVIEW_DETAIL_DRAWER("wayfinding_overview_detail_drawer"),
    WAYFINDING_SCAN_DETAIL_DRAWER("wayfinding_scan_detail_drawer"),
    WAYFINDING_SELECTION_DETAIL_DRAWER("wayfinding_selection_detail_drawer"),
    WAYFINDING_GATHER_PACKAGES("wayfinding_gather_packages"),
    LHY_SCAN_PACKAGES("lhy_scan_packages"),
    GO_TO_LOCATION_DETAIL_DRAWER("go_to_location_detail_drawer"),
    GO_TO_LOCATION(CheckInStateMachineStates.GO_TO_LOCATION),
    MMOT_GATE(MMOTGateKt.TAG),
    NONE("");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String tag;

    HostScreenTag(String str) {
        this.tag = str;
    }

    public static EnumEntries<HostScreenTag> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }
}
