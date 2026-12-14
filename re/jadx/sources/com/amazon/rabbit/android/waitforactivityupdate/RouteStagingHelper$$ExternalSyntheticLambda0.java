package com.amazon.rabbit.android.waitforactivityupdate;

import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewView;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class RouteStagingHelper$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Function f$1;

    public /* synthetic */ RouteStagingHelper$$ExternalSyntheticLambda0(int i2, Object obj, Function function) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = function;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return RouteStagingHelper.isPickupStopBlockedWithParallelLoading$lambda$0$1((RouteStagingHelper) this.f$0, (Function1) this.f$1, ((Boolean) obj).booleanValue());
            default:
                return WayfindingOverviewView.shouldGoOnline$lambda$0((WayfindingOverviewView) this.f$0, (Function0) this.f$1, ((Boolean) obj).booleanValue());
        }
    }
}
