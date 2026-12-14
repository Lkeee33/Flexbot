package com.amazon.rabbit.utrtelemetry.workflows;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CheckinTelemetryWorkflowType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/workflows/CheckinTelemetryWorkflowType;", "Lcom/amazon/rabbit/utrtelemetry/workflows/UTRWorkflowType;", "", "spanName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSpanName", "()Ljava/lang/String;", "NFC_SCREEN", "NFC_SESSION_UPDATE_CALL_DURATION", "DL_SCREEN", "CHECKIN_INFO_SCREEN", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CheckinTelemetryWorkflowType implements UTRWorkflowType {
    NFC_SCREEN("utr_checkin_nfc_screen"),
    NFC_SESSION_UPDATE_CALL_DURATION("utr_checkin_nfc_session_update_call_duration"),
    DL_SCREEN("utr_checkin_dl_screen"),
    CHECKIN_INFO_SCREEN("utr_checkin_info_screen");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String spanName;

    CheckinTelemetryWorkflowType(String str) {
        this.spanName = str;
    }

    public static EnumEntries<CheckinTelemetryWorkflowType> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.utrtelemetry.workflows.UTRWorkflowType
    public String getSpanName() {
        return this.spanName;
    }
}
