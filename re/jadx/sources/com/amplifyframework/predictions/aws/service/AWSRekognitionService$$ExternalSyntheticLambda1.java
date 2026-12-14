package com.amplifyframework.predictions.aws.service;

import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.governmentid.capture.CaptureRenderer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class AWSRekognitionService$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AWSRekognitionService$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AWSRekognitionService.recognizeCelebrities$lambda$2((Throwable) obj);
            default:
                return CaptureRenderer.renderWaitForAutoCapture$lambda$5$lambda$4$lambda$2((WorkflowAction.Updater) obj);
        }
    }
}
