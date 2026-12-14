package com.bugsnag.android;

import com.amazon.transportstops.model.TransportVectorObjectState;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: DeliveryStatus.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/DeliveryStatus;", "", "(Ljava/lang/String;I)V", TransportVectorObjectState.DELIVERED, "UNDELIVERED", "FAILURE", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum DeliveryStatus {
    DELIVERED,
    UNDELIVERED,
    FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: DeliveryStatus.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/DeliveryStatus$Companion;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @JvmStatic
        public static DeliveryStatus forHttpResponseCode(int i2) {
            if (200 > i2 || i2 >= 300) {
                return (400 > i2 || i2 >= 500 || i2 == 408 || i2 == 429) ? DeliveryStatus.UNDELIVERED : DeliveryStatus.FAILURE;
            }
            return DeliveryStatus.DELIVERED;
        }
    }

    @JvmStatic
    public static final DeliveryStatus forHttpResponseCode(int i2) {
        INSTANCE.getClass();
        return Companion.forHttpResponseCode(i2);
    }

    public static EnumEntries<DeliveryStatus> getEntries() {
        return $ENTRIES;
    }
}
