package com.amazon.rabbit.android.presentation.pickup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateTRContext.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/UpdateTRContext;", "", "transportObjectReason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "rescheduleTimeWindow", "", "needStopRefresh", "", "<init>", "(Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Ljava/lang/String;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateTRContext {
    public static final int $stable = 0;
    public final Boolean needStopRefresh;
    public final String rescheduleTimeWindow;
    public final TransportObjectReason transportObjectReason;

    public UpdateTRContext(TransportObjectReason transportObjectReason, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        this.transportObjectReason = transportObjectReason;
        this.rescheduleTimeWindow = str;
        this.needStopRefresh = bool;
    }
}
