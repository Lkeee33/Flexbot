package com.withpersona.sdk2.inquiry.ui;

import androidx.camera.video.internal.encoder.EncoderCallback;
import com.amplifyframework.predictions.aws.operation.AWSIdentifyOperation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SignatureBottomSheetController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SignatureBottomSheetController$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SignatureBottomSheetController.show$lambda$2((SignatureBottomSheetController) obj);
                break;
            case 1:
                ((EncoderCallback) obj).onEncodePaused();
                break;
            default:
                ((AWSIdentifyOperation) obj).lambda$startTextDetection$3();
                break;
        }
    }
}
