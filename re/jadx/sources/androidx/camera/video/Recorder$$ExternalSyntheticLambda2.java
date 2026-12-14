package androidx.camera.video;

import androidx.appcompat.widget.Toolbar;
import androidx.camera.video.internal.audio.AudioSourceAccessException;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Recorder$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Recorder$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, InvalidConfigException, AudioSourceAccessException {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Recorder) obj).tryServicePendingRecording();
                break;
            default:
                ((Toolbar) obj).invalidateMenu();
                break;
        }
    }
}
