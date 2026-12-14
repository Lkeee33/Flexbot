package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.dsplite.DSPLiteWorkflowManagerRouter;
import com.withpersona.sdk2.inquiry.steps.ui.components.SheetComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class NestedUiBottomSheetController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ NestedUiBottomSheetController$$ExternalSyntheticLambda2(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NestedUiBottomSheetController.show$lambda$3((SheetComponent) this.f$0, (NestedUiBottomSheetController) this.f$1, (View) this.f$2);
            case 1:
                return RabbitDrawerManager.setUpCurrentStopButton$lambda$0$0$0((RabbitDrawerManager) this.f$0, (Stop) this.f$1, (String) this.f$2);
            default:
                return DSPLiteWorkflowManagerRouter.attachLaunchRouteOverviewRouter$lambda$0$0((DSPLiteWorkflowManagerRouter) this.f$0, (String) this.f$1, (String) this.f$2);
        }
    }
}
