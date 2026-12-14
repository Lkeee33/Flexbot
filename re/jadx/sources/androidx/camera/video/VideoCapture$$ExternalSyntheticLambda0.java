package androidx.camera.video;

import androidx.room.MultiInstanceInvalidationClient;
import com.amazon.rabbit.android.auth.loginv2.CountryPicker;
import com.scandit.datacapture.barcode.pick.ui.BarcodePickView;
import org.webrtc.EglBase14Impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VideoCapture$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VideoCapture$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((VideoCapture) obj).notifyReset();
                break;
            case 1:
                MultiInstanceInvalidationClient.removeObserverRunnable$lambda$2((MultiInstanceInvalidationClient) obj);
                break;
            case 2:
                ((CountryPicker) obj).dismiss();
                break;
            case 3:
                BarcodePickView.a((BarcodePickView) obj);
                break;
            default:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
        }
    }
}
