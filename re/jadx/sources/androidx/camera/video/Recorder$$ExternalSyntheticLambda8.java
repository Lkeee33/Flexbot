package androidx.camera.video;

import androidx.camera.video.internal.encoder.Encoder;
import com.amazon.rabbit.android.presentation.home.dsp.WaitForWorkActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Recorder$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Recorder$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                Recorder.lambda$stopInternal$13((Encoder) obj);
                break;
            default:
                ((WaitForWorkActivity) obj).lambda$refreshItinerary$1();
                break;
        }
    }
}
