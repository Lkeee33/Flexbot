package androidx.camera.view;

import android.content.Context;
import androidx.camera.core.CameraSelector;
import com.amazon.rabbit.chat.talktosupport.bric.TalkToSupportRouter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CameraController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ CameraController$$ExternalSyntheticLambda7(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((CameraController) this.f$0).lambda$setCameraSelector$3((CameraSelector) this.f$1);
                break;
            default:
                ((TalkToSupportRouter) this.f$0).showBottomSheetInternal((Context) this.f$1);
                break;
        }
    }
}
