package com.amazon.driversafety.telematics;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.camera.core.imagecapture.TakePictureRequest;
import com.amazon.rabbit.android.presentation.indigo.IndigoTab;
import com.amazon.rabbit.android.react.NativeIndigoTabBarModule;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class DataCollection$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DataCollection$$ExternalSyntheticLambda7(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DataCollection.removeAccelerationWatcher$lambda$0((DataCollection) this.f$0, (AccelerationWatcher) this.f$1);
                break;
            case 1:
                ((TakePictureRequest) this.f$0).lambda$onPostviewBitmapAvailable$4((Bitmap) this.f$1);
                break;
            case 2:
                NativeIndigoTabBarModule.setSelectedTab$lambda$1((NativeIndigoTabBarModule) this.f$0, (IndigoTab) this.f$1);
                break;
            default:
                BasicSelfieCaptureViewController.setFinalizingCoverVisibility$lambda$11((BasicSelfieCaptureViewController) this.f$0, (FrameLayout) this.f$1);
                break;
        }
    }
}
