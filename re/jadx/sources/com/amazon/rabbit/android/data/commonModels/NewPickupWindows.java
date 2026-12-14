package com.amazon.rabbit.android.data.commonModels;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.data.time.TimeWindow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewPickupWindows.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/commonModels/NewPickupWindows;", "", "cReturnPickupWindows", "", "Lcom/amazon/rabbit/android/shared/data/time/TimeWindow;", "mfnPickupWindows", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewPickupWindows {
    public static final int $stable = 8;
    public final List<TimeWindow> cReturnPickupWindows;
    public final List<TimeWindow> mfnPickupWindows;

    /* JADX WARN: Multi-variable type inference failed */
    public NewPickupWindows(List<? extends TimeWindow> cReturnPickupWindows, List<? extends TimeWindow> mfnPickupWindows) {
        Intrinsics.checkNotNullParameter(cReturnPickupWindows, "cReturnPickupWindows");
        Intrinsics.checkNotNullParameter(mfnPickupWindows, "mfnPickupWindows");
        this.cReturnPickupWindows = cReturnPickupWindows;
        this.mfnPickupWindows = mfnPickupWindows;
    }
}
