package androidx.camera.video.internal.audio;

import android.view.View;
import com.amazon.rabbit.android.accesspoints.business.coreblelockers.CoreBleManager;
import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConnectionStatus;
import com.scandit.datacapture.core.internal.sdk.extensions.ViewExtensionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioSource$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ AudioSource$$ExternalSyntheticLambda8(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((AudioSource) this.f$0).lambda$postMaxAmplitude$11((AudioSource.AudioSourceCallback) this.f$1);
                break;
            case 1:
                CoreBleManager.updateStatus$lambda$0((CoreBleManager) this.f$0, (CoreBleConnectionStatus) this.f$1);
                break;
            default:
                ViewExtensionsKt.a((Function1) this.f$0, (View) this.f$1);
                break;
        }
    }
}
