package com.amazon.rabbit.android.adaptiveguardrails.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FeatureGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/FeatureGate;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ATTENDED_POD_NO_BUSINESS_HOURS", "GEOFENCE_DISTANCE_TO_CENTER_CHECK", "ATTENDED_THIRD_PARTY_POD_REASON_CODE_ONLY", "CDP_MAILROOM_LOCATION_MISMATCH", "HUMAN_IN_PHOTO", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FeatureGate {
    ATTENDED_POD_NO_BUSINESS_HOURS("ATTENDED_POD_NO_BUSINESS_HOURS"),
    GEOFENCE_DISTANCE_TO_CENTER_CHECK("GEOFENCE_DISTANCE_TO_CENTER_CHECK"),
    ATTENDED_THIRD_PARTY_POD_REASON_CODE_ONLY("ATTENDED_THIRD_PARTY_POD_REASON_CODE_ONLY"),
    CDP_MAILROOM_LOCATION_MISMATCH("CDP_MAILROOM_LOCATION_MISMATCH"),
    HUMAN_IN_PHOTO("HUMAN_IN_PHOTO");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    FeatureGate(String str) {
        this.value = str;
    }

    public static EnumEntries<FeatureGate> getEntries() {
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
