package androidx.compose.ui.text.input;

import androidx.camera.video.internal.audio.BufferedAudioStream;
import com.amazon.rabbit.android.routepause.business.BlockingEnforcementManagerImpl;
import com.withpersona.sdk2.inquiry.shared.ui.dotsIndicator.Pi2DotsTabIndicator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TextInputServiceAndroid$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TextInputServiceAndroid$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TextInputServiceAndroid.sendInputCommand$lambda$0((TextInputServiceAndroid) obj);
                break;
            case 1:
                ((BufferedAudioStream) obj).collectAudioData();
                break;
            case 2:
                BlockingEnforcementManagerImpl.showDelayedToastAlert$lambda$0((BlockingEnforcementManagerImpl) obj);
                break;
            default:
                ((Pi2DotsTabIndicator) obj).refreshDots();
                break;
        }
    }
}
