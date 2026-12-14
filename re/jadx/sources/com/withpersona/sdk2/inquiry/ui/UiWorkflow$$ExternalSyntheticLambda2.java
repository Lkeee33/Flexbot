package com.withpersona.sdk2.inquiry.ui;

import com.amazon.rabbit.platform.messagebus.Processor;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanView;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.squareup.workflow1.WorkflowAction;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiWorkflow$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UiWorkflow$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return UiWorkflow.render$lambda$35$lambda$34$lambda$31((UiWorkflow) obj2, (WorkflowAction.Updater) obj);
            case 1:
                return SynchronizedMessageBusQueueServiceManagerInternal.outboxEnqueueProcessorChain$lambda$0((SynchronizedMessageBusQueueServiceManagerInternal) obj2, (Processor.Chain.Builder) obj);
            case 2:
                return SinglePackageScanView.setupTreeAdapter$lambda$0((SinglePackageScanView) obj2, ((Boolean) obj).booleanValue());
            default:
                return NavigationViewV2.subscribeViews$lambda$0$10((NavigationViewV2) obj2, (Boolean) obj);
        }
    }
}
