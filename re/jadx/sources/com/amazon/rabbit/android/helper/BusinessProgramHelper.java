package com.amazon.rabbit.android.helper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessProgramHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/helper/BusinessProgramHelper;", "", "<init>", "()V", "isAmxlCReturnPickup", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "trs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "isAmxlProgram", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BusinessProgramHelper {
    public static final int $stable = 0;

    @Inject
    public BusinessProgramHelper() {
    }

    public boolean isAmxlCReturnPickup(Stop stop, Iterable<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(trs, "trs");
        return StopHelper.isCReturnPickup(stop) && isAmxlProgram(trs);
    }

    public boolean isAmxlProgram(Iterable<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(trs, "trs");
        return TransportRequest.INSTANCE.containsAnyHeavyBulkyTrs(trs);
    }
}
