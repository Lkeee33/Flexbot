package com.amazon.rabbit.android.data.sync;

import androidx.camera.video.internal.audio.BufferedAudioStream;
import com.amazon.rabbit.android.presentation.core.BaseAuthenticatedWebViewFragment;
import com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class SyncSchedulerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SyncSchedulerImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SyncSchedulerImpl.OnTickListener) obj).onTick();
                break;
            case 1:
                ((BufferedAudioStream) obj).lambda$release$2();
                break;
            case 2:
                BaseAuthenticatedWebViewFragment.WebAppInterface.clearHistory$lambda$0((BaseAuthenticatedWebViewFragment) obj);
                break;
            default:
                ((Pi2DotsTabIndicator) obj).refreshDots();
                break;
        }
    }
}
