package com.amazon.driversafety.telematics;

import androidx.camera.video.internal.audio.AudioStream;
import com.amazon.rabbit.android.presentation.core.BaseAuthenticatedWebViewFragment;
import com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class DataCollection$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DataCollection$$ExternalSyntheticLambda10(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DataCollection.cleanupSensorMocking$lambda$1((DataCollection) obj);
                break;
            case 1:
                ((AudioStream.AudioStreamCallback) obj).onSilenceStateChanged(true);
                break;
            case 2:
                BaseAuthenticatedWebViewFragment.WebAppInterface.goBackOrSignOut$lambda$0((BaseAuthenticatedWebViewFragment) obj);
                break;
            default:
                ((Pi2DotsTabIndicator) obj).refreshDots();
                break;
        }
    }
}
