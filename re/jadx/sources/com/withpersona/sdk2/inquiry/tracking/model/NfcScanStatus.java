package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.lasthundredyards.notes.checkIfnotesscreentoskip.CheckIfNotesScreenToSkipTask;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = false)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Started", CommunicationMetricFailedReason.SUCCESS, CheckIfNotesScreenToSkipTask.STATUS_SKIPPED_NOTES, "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum NfcScanStatus {
    Started,
    Success,
    Skipped;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<NfcScanStatus> getEntries() {
        return $ENTRIES;
    }
}
