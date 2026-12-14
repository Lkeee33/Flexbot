package com.amazon.flex.scheduling.coachmarks;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: Coachmarks.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/coachmarks/CoachmarkArbiter;", "", "<init>", "()V", "_holder", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "holder", "Lkotlinx/coroutines/flow/StateFlow;", "getHolder", "()Lkotlinx/coroutines/flow/StateFlow;", "claim", "", "coachmarkId", "release", "", "isHeldByAnother", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoachmarkArbiter {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _holder = StateFlowKt.MutableStateFlow(null);

    public final boolean claim(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        if (this._holder.getValue() == null) {
            this._holder.setValue(coachmarkId);
        }
        return Intrinsics.areEqual(this._holder.getValue(), coachmarkId);
    }

    public final StateFlow<String> getHolder() {
        return this._holder;
    }

    public final boolean isHeldByAnother(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        String value = this._holder.getValue();
        return (value == null || Intrinsics.areEqual(value, coachmarkId)) ? false : true;
    }

    public final void release(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        if (Intrinsics.areEqual(this._holder.getValue(), coachmarkId)) {
            this._holder.setValue(null);
        }
    }
}
