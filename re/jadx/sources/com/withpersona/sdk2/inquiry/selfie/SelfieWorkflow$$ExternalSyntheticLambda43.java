package com.withpersona.sdk2.inquiry.selfie;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.runtime.DisposableEffectScope;
import com.amazon.location.engine.source.FusedLocationProviderSource;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager;
import com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker;
import com.withpersona.sdk2.inquiry.shared.VideoChunk;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SelfieWorkflow$$ExternalSyntheticLambda43 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SelfieWorkflow$$ExternalSyntheticLambda43(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SelfieWorkflow.renderAcquireNextPose$lambda$27((SelfieWorkflow.Input) this.f$0, (SelfieWorkflow) this.f$1, (VideoChunk) obj);
            case 1:
                return InfiniteTransitionKt.animateValue$lambda$2$0((InfiniteTransition) this.f$0, (InfiniteTransition.TransitionAnimationState) this.f$1, (DisposableEffectScope) obj);
            case 2:
                return FusedLocationProviderSource.listenForLocationUpdates$lambda$0((FusedLocationProviderSource) this.f$0, (Function1) this.f$1, (Void) obj);
            case 3:
                return SynchronizedMessageBusQueueServiceManagerInternal.synchronizedStart$lambda$3((SynchronizedMessageBusQueueServiceManagerInternal) this.f$0, (IRabbitEvent) this.f$1, (Result) obj);
            default:
                return DocumentStepStateManager.handleState$lambda$17((DocumentStepStateManager) this.f$0, (DocumentWorkflow.State) this.f$1, (PermissionRequestWorker.Output) obj);
        }
    }
}
