package com.amazon.rabbit.utrtelemetry.attributes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RouteAssignmentAttributeKeys.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/attributes/RouteAssignmentAttributeKeys;", "Lcom/amazon/rabbit/utrtelemetry/attributes/UTRTelemetryAttributeKeys;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "OVERVIEW_TYPE", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RouteAssignmentAttributeKeys implements UTRTelemetryAttributeKeys {
    OVERVIEW_TYPE("overviewType");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String stringValue;

    RouteAssignmentAttributeKeys(String str) {
        this.stringValue = str;
    }

    public static EnumEntries<RouteAssignmentAttributeKeys> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.utrtelemetry.attributes.UTRTelemetryAttributeKeys
    public String getStringValue() {
        return this.stringValue;
    }
}
