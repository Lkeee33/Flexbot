package androidx.appcompat.app;

import android.content.Context;
import androidx.camera.lifecycle.ProcessCameraProvider;
import com.amazon.rabbit.android.business.weblabs.RabbitWeblabClientImpl;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleReader;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppCompatDelegate$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AppCompatDelegate$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1((Context) obj);
                break;
            case 1:
                ProcessCameraProvider.shutdownAsync$lambda$0((ProcessCameraProvider) obj);
                break;
            case 2:
                RabbitWeblabClientImpl._init_$lambda$0((RabbitWeblabClientImpl) obj);
                break;
            default:
                IsoMdlBleReader.start$lambda$0((IsoMdlBleReader) obj);
                break;
        }
    }
}
