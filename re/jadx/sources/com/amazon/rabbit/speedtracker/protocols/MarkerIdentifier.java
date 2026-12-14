package com.amazon.rabbit.speedtracker.protocols;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MarkerIdentifier.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/speedtracker/protocols/MarkerIdentifier;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "VIEW_CREATED", "VIEW_LOADED", "STATE_LAUNCHED", "COMPLETED_WORKFLOW", "INTERRUPTED_RETURN", "INTERRUPTED_UTD", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MarkerIdentifier {
    VIEW_CREATED("viewCreated"),
    VIEW_LOADED("viewLoaded"),
    STATE_LAUNCHED("stateLaunched"),
    COMPLETED_WORKFLOW("completeDelivery"),
    INTERRUPTED_RETURN("interruptedReturn"),
    INTERRUPTED_UTD("interruptedUTD");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    MarkerIdentifier(String str) {
        this.value = str;
    }

    public static EnumEntries<MarkerIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
