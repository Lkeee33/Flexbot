package com.amazon.rabbit.android.adaptiveguardrails.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RuleName.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0013\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GEOFENCE_CHECK", "OFFLINE_NUDGE", "PROOF_OF_DELIVERY_REQUIREMENT", "PHONE_NUMBER_VERIFICATION", "EXCEPTION_PHOTO_REQUIREMENT", "NOTES_GATE_ACKNOWLEDGEMENT", "SCAN_EVIDENCE", "RETURN_GUARDRAIL", "PHOTO_FEEDBACK", "PHOTO_LOCATION_MATCH", "PHOTO_LOCATION_MATCH_ELIGIBILITY", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RuleName {
    GEOFENCE_CHECK("GEOFENCE_CHECK"),
    OFFLINE_NUDGE("OFFLINE_NUDGE"),
    PROOF_OF_DELIVERY_REQUIREMENT("PROOF_OF_DELIVERY_REQUIREMENT"),
    PHONE_NUMBER_VERIFICATION("PHONE_NUMBER_VERIFICATION"),
    EXCEPTION_PHOTO_REQUIREMENT("EXCEPTION_PHOTO_REQUIREMENT"),
    NOTES_GATE_ACKNOWLEDGEMENT("NOTES_GATE_ACKNOWLEDGEMENT"),
    SCAN_EVIDENCE("SCAN_EVIDENCE"),
    RETURN_GUARDRAIL("RETURN_GUARDRAIL"),
    PHOTO_FEEDBACK("PHOTO_FEEDBACK"),
    PHOTO_LOCATION_MATCH("PHOTO_LOCATION_MATCH"),
    PHOTO_LOCATION_MATCH_ELIGIBILITY("PHOTO_LOCATION_MATCH_ELIGIBILITY");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    RuleName(String str) {
        this.value = str;
    }

    public static EnumEntries<RuleName> getEntries() {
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
