package com.amazon.flex.rabbit.sentinel.utils;

import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbit.returns.business.revy.ftux.RevyADOLSelectionGuidanceFtuxModalKt;
import com.withpersona.sdk2.inquiry.permissions.OldBottomSheetDialogView;
import com.withpersona.sdk2.inquiry.permissions.databinding.Pi2RequestPermissionRationaleBinding;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class ExecutionThreadImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ExecutionThreadImpl$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ExecutionThreadImpl.executeNextInstruction$lambda$0((ExecutionThreadImpl) this.f$0, (Instruction) this.f$1);
            case 1:
                return RevyADOLSelectionGuidanceFtuxModalKt.buildRevyADOLSelectionGuidanceFtuxModal$lambda$3$0((Ref$BooleanRef) this.f$0, (Function1) this.f$1);
            default:
                return OldBottomSheetDialogView.showRendering$lambda$12$lambda$11((Pi2RequestPermissionRationaleBinding) this.f$0, (OldBottomSheetDialogView) this.f$1);
        }
    }
}
