package com.amazon.rabbit.android.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RecordItineraryActionsInterceptor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/network/InterceptionDepth;", "", "<init>", "(Ljava/lang/String;I)V", "SUMMARY", "ACTIONS", "STOPS", "emitsEntityEvents", "", "getEmitsEntityEvents", "()Z", "looksUpStops", "getLooksUpStops", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InterceptionDepth {
    SUMMARY,
    ACTIONS,
    STOPS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<InterceptionDepth> getEntries() {
        return $ENTRIES;
    }

    public final boolean getEmitsEntityEvents() {
        return compareTo(ACTIONS) >= 0;
    }

    public final boolean getLooksUpStops() {
        return compareTo(STOPS) >= 0;
    }
}
