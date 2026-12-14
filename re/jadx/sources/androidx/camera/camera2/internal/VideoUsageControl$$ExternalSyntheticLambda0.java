package androidx.camera.camera2.internal;

import androidx.camera.core.processing.concurrent.DualSurfaceProcessor;
import com.amazon.rabbit.android.presentation.core.HelpOptions;
import com.google.firebase.installations.FirebaseInstallations;
import com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow.r;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VideoUsageControl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VideoUsageControl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                VideoUsageControl.decrementUsage$lambda$1((VideoUsageControl) obj);
                break;
            case 1:
                ((DualSurfaceProcessor) obj).lambda$release$4();
                break;
            case 2:
                ((HelpOptions) obj).hideHelpOptions();
                break;
            case 3:
                ((FirebaseInstallations) obj).doRegistrationOrRefresh();
                break;
            default:
                r.a((r) obj);
                break;
        }
    }
}
