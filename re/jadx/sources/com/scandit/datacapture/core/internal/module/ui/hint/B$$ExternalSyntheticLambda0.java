package com.scandit.datacapture.core.internal.module.ui.hint;

import android.graphics.drawable.AnimatedVectorDrawable;
import com.amazon.rabbit.android.presentation.home.dsp.DspHomeScreenFragment;
import com.amazonaws.mobileconnectors.iot.AWSIotMqttManagerFixed;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class B$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ B$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                B.a((AnimatedVectorDrawable) obj);
                break;
            case 1:
                ((DspHomeScreenFragment) obj).lambda$performTakeSelfieValidation$5();
                break;
            default:
                ((AWSIotMqttManagerFixed) obj).publishMessagesFromQueue();
                break;
        }
    }
}
