package androidx.lifecycle;

import androidx.camera.camera2.internal.VideoUsageControl;
import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ProcessLifecycleOwner$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ProcessLifecycleOwner$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) obj);
                break;
            case 1:
                VideoUsageControl.incrementUsage$lambda$0((VideoUsageControl) obj);
                break;
            case 2:
                GuidedNonAmazonLockerActivity.refreshPackageDataAfterReturn$lambda$0((GuidedNonAmazonLockerActivity) obj);
                break;
            default:
                DeviceEventManagerModule.invokeDefaultBackPressRunnable$lambda$0((DefaultHardwareBackBtnHandler) obj);
                break;
        }
    }
}
