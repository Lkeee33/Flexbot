package com.amazon.rabbit.android.shared.view;

import com.squareup.workflow1.StatefulWorkflow;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RabbitToolbar$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RabbitToolbar$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return RabbitToolbar.showHelpDialog$lambda$1((RabbitToolbar) this.f$0, (Function1) this.f$1, (String) obj);
            default:
                return SelfieWorkflow.renderCountdownToManualCapture$lambda$72((SelfieWorkflow) this.f$0, (StatefulWorkflow.RenderContext) this.f$1, (Throwable) obj);
        }
    }
}
