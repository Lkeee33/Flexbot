package com.swmansion.rnscreens;

import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.material.DrawerState;
import androidx.compose.ui.text.input.EditCommand;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.android.thirdpartylockers.presentation.guidednonamazonlocker.GuidedNonAmazonLockerShimCommandHandler;
import com.amazon.rabbit.onroad.workflow.StopExecutionPrepareViewSummaryInputWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ScreenStack$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScreenStack$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$0((ScreenStack) obj2, (ScreenFragmentWrapper) obj));
            case 1:
                return RecordingInputConnection.performHandwritingGesture$lambda$0((RecordingInputConnection) obj2, (EditCommand) obj);
            case 2:
                return Float.valueOf(DrawerState.anchoredDraggableState$lambda$0((DrawerState) obj2, ((Float) obj).floatValue()));
            case 3:
                return GuidedNonAmazonLockerShimCommandHandler.confirmRunner$lambda$0((GuidedNonAmazonLockerShimCommandHandler) obj2, (Function1) obj);
            default:
                return StopExecutionPrepareViewSummaryInputWorkflow.AttemptedStopInput.before$lambda$0((StopExecutionPrepareViewSummaryInputWorkflow.AttemptedStopInput) obj2, (JsonObjectBuilder) obj);
        }
    }
}
