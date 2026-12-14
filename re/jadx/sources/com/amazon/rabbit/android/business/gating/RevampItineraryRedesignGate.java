package com.amazon.rabbit.android.business.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: RevampItineraryRedesignGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/RevampItineraryRedesignGate;", "", "isItineraryListEnabled", "", "shouldHideSortZoneLabel", "isMapFilteringEnabled", "isFilteredStopDotEnabled", "isDeliverEaseExpansionEnabled", "isBuildingNotesConsolidationEnabled", "isNotesDedupEnabled", "isLocationBreakdownDataEnabled", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevampItineraryRedesignGate {
    boolean isBuildingNotesConsolidationEnabled();

    boolean isDeliverEaseExpansionEnabled();

    boolean isFilteredStopDotEnabled();

    boolean isItineraryListEnabled();

    boolean isLocationBreakdownDataEnabled();

    boolean isMapFilteringEnabled();

    boolean isNotesDedupEnabled();

    boolean shouldHideSortZoneLabel();
}
