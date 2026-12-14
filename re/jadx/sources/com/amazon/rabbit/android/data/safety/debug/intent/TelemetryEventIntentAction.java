package com.amazon.rabbit.android.data.safety.debug.intent;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TelemetryEventIntentAction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/safety/debug/intent/TelemetryEventIntentAction;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "AUTO_ACCIDENT", "ABSOLUTE_SPEED", "HARD_BREAKING", "HARD_CORNERING", "HARD_ACCELERATION", "RANDOM", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TelemetryEventIntentAction {
    AUTO_ACCIDENT("com.amazon.rabbit.data.safety.telematics.event.auto_accident"),
    ABSOLUTE_SPEED("com.amazon.rabbit.data.safety.telematics.event.absolute_speed"),
    HARD_BREAKING("com.amazon.rabbit.data.safety.telematics.event.hard_breaking"),
    HARD_CORNERING("com.amazon.rabbit.data.safety.telematics.event.hard_cornering"),
    HARD_ACCELERATION("com.amazon.rabbit.data.safety.telematics.event.hard_acceleration"),
    RANDOM("com.amazon.rabbit.data.safety.telematics.event.random");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String stringValue;

    TelemetryEventIntentAction(String str) {
        this.stringValue = str;
    }

    public static EnumEntries<TelemetryEventIntentAction> getEntries() {
        return $ENTRIES;
    }

    public final String getStringValue() {
        return this.stringValue;
    }
}
