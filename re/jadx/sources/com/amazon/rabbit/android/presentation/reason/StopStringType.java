package com.amazon.rabbit.android.presentation.reason;

import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.amazon.transportstops.model.StopType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopStringType.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reason/StopStringType;", "", "<init>", "(Ljava/lang/String;I)V", "PICKUP", "DELIVERY", "EXCHANGE", "C_RETURN_PICKUP", StopType.MFN_PICKUP, "STORE_PICKUP", StopType.BULK_DELIVERY, "COMMINGLED", "RETURN", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum StopStringType {
    PICKUP,
    DELIVERY,
    EXCHANGE,
    C_RETURN_PICKUP,
    MFN_PICKUP,
    STORE_PICKUP,
    BULK_DELIVERY,
    COMMINGLED,
    RETURN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: StopStringType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reason/StopStringType$Companion;", "", "<init>", "()V", "ofStop", "Lcom/amazon/rabbit/android/presentation/reason/StopStringType;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final StopStringType ofStop(Stop stop) {
            Intrinsics.checkNotNullParameter(stop, "stop");
            if (StopHelper.isMFNPickup(stop)) {
                return StopStringType.MFN_PICKUP;
            }
            if (StopHelper.isCReturnPickup(stop)) {
                return StopStringType.C_RETURN_PICKUP;
            }
            if (StopHelper.isStorePickup(stop)) {
                return StopStringType.STORE_PICKUP;
            }
            if (StopHelper.isDelivery(stop)) {
                return StopStringType.DELIVERY;
            }
            if (StopHelper.isBulkDelivery(stop)) {
                return StopStringType.BULK_DELIVERY;
            }
            if (StopHelper.isExchange(stop)) {
                return StopStringType.EXCHANGE;
            }
            if (StopHelper.isCommingled(stop)) {
                return StopStringType.COMMINGLED;
            }
            return StopHelper.isReturn(stop) ? StopStringType.RETURN : StopStringType.PICKUP;
        }
    }

    public static EnumEntries<StopStringType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final StopStringType ofStop(Stop stop) {
        return INSTANCE.ofStop(stop);
    }
}
