package com.withpersona.sdk2.inquiry.selfie;

import aws.smithy.kotlin.runtime.serde.formurl.FormUrlStructSerializer;
import aws.smithy.kotlin.runtime.serde.formurl.QueryLiteral;
import com.amazon.rabbit.android.guidance.creategeofenceguidanceinput.CreateGeofenceGuidanceInputFragment;
import com.amazon.rabbit.android.presentation.biometrics.sentinel.blockingV1.SentinelBlockingV1Interactor;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SelfieWorkflow$$ExternalSyntheticLambda13 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SelfieWorkflow$$ExternalSyntheticLambda13(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SelfieWorkflow.renderWaitForWebRtcSetup$lambda$39$lambda$36$lambda$34((SelfieWorkflow) this.f$0, (SelfieWorkflow.Input) this.f$1);
            case 1:
                return FormUrlStructSerializer.lambda$2$lambda$1((FormUrlStructSerializer) this.f$0, (QueryLiteral) this.f$1);
            case 2:
                return CreateGeofenceGuidanceInputFragment.onFailure$lambda$1((CreateGeofenceGuidanceInputFragment) this.f$0, (Throwable) this.f$1);
            default:
                return SentinelBlockingV1Interactor.attachDocumentObserver$lambda$1$0((Timer) this.f$0, (SentinelBlockingV1Interactor) this.f$1);
        }
    }
}
