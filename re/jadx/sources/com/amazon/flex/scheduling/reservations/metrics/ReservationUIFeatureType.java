package com.amazon.flex.scheduling.reservations.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReservationMetricKeys.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/metrics/ReservationUIFeatureType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CALENDAR", "HOME_SCREEN", "SCHEDULED_ASSIGNMENT_SCREEN", "SCHEDULES_LIST", "SUBSTITUTION_SCREEN", "LPV_MORE_INFO_DIALOG", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReservationUIFeatureType {
    CALENDAR("Calendar"),
    HOME_SCREEN("HomeScreen"),
    SCHEDULED_ASSIGNMENT_SCREEN("ScheduledAssignmentDetails"),
    SCHEDULES_LIST("SchedulesList"),
    SUBSTITUTION_SCREEN("SubstitutionScreen"),
    LPV_MORE_INFO_DIALOG("Reservations_LPVMoreInfoDialog");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    ReservationUIFeatureType(String str) {
        this.value = str;
    }

    public static EnumEntries<ReservationUIFeatureType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
