package com.amplifyframework.predictions.aws.operation;

import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class AWSTranslateTextOperation$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AWSTranslateTextOperation$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AWSTranslateTextOperation) obj).lambda$start$0();
                break;
            default:
                CameraScreenRunner.AnonymousClass1.onResume$lambda$0((CameraScreenRunner) obj);
                break;
        }
    }
}
