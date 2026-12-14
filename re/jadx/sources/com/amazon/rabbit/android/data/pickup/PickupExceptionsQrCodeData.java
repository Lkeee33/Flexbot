package com.amazon.rabbit.android.data.pickup;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupException.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/pickup/PickupExceptionsQrCodeData;", "", "transporterId", "", "pickupExceptions", "", "Lcom/amazon/rabbit/android/data/pickup/PickupException;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTransporterId", "()Ljava/lang/String;", "getPickupExceptions", "()Ljava/util/List;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PickupExceptionsQrCodeData {
    public static final int $stable = 8;
    private final List<PickupException> pickupExceptions;
    private final String transporterId;

    public PickupExceptionsQrCodeData(String transporterId, List<PickupException> pickupExceptions) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(pickupExceptions, "pickupExceptions");
        this.transporterId = transporterId;
        this.pickupExceptions = pickupExceptions;
    }

    public final List<PickupException> getPickupExceptions() {
        return this.pickupExceptions;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }
}
