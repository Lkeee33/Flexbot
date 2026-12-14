package androidx.camera.core.impl;

import android.view.View;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.BasicSelfieCaptureViewControllerKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ConstantObservable$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ConstantObservable$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ConstantObservable) this.f$0).lambda$addObserver$0((Observable.Observer) this.f$1);
                break;
            default:
                BasicSelfieCaptureViewControllerKt.animateOut$lambda$4((View) this.f$0, (Function0) this.f$1);
                break;
        }
    }
}
