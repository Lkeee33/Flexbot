package com.amazon.rabbit.android.adaptiveguardrails.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ActionType.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0011\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/ActionType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "REQUIRE_PROOF_OF_DELIVERY", "REQUIRE_PROOF_OF_EXCEPTION", "HARDBLOCK", "OFFLINE_NUDGE", "SHOW_NOTES_ACKNOWLEDGEMENT", "SCAN_EVIDENCE_HARDBLOCK", "RETURN_GUARDRAIL_SDS_FRICTION", "SHOW_PHOTO_FEEDBACK", "PHOTO_LOCATION_MATCH_ELIGIBLE", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ActionType {
    REQUIRE_PROOF_OF_DELIVERY("REQUIRE_PROOF_OF_DELIVERY"),
    REQUIRE_PROOF_OF_EXCEPTION("REQUIRE_PROOF_OF_EXCEPTION"),
    HARDBLOCK("HARDBLOCK"),
    OFFLINE_NUDGE("OFFLINE_NUDGE"),
    SHOW_NOTES_ACKNOWLEDGEMENT("SHOW_NOTES_ACKNOWLEDGEMENT"),
    SCAN_EVIDENCE_HARDBLOCK("SCAN_EVIDENCE_HARDBLOCK"),
    RETURN_GUARDRAIL_SDS_FRICTION("RETURN_GUARDRAIL_SDS_FRICTION"),
    SHOW_PHOTO_FEEDBACK("SHOW_PHOTO_FEEDBACK"),
    PHOTO_LOCATION_MATCH_ELIGIBLE("PHOTO_LOCATION_MATCH_ELIGIBLE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    ActionType(String str) {
        this.value = str;
    }

    public static EnumEntries<ActionType> getEntries() {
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
