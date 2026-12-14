package androidx.core.content.res;

import android.graphics.Typeface;
import com.amazon.rabbit.android.business.tasks.getRelatedTrs.GetRelatedTrsRunnable;
import com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleError;
import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ResourcesCompat$FontCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ResourcesCompat$FontCallback$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ResourcesCompat.FontCallback) this.f$0).lambda$callbackSuccessAsync$0((Typeface) this.f$1);
                break;
            case 1:
                ((GetRelatedTrsRunnable) this.f$0).lambda$onInvalidBarcodeScanned$3((String) this.f$1);
                break;
            default:
                IsoMdlBleBackend$listener$1.onError$lambda$0((IsoMdlBleBackend$listener$1) this.f$0, (NativeIsoMdlBleError) this.f$1);
                break;
        }
    }
}
