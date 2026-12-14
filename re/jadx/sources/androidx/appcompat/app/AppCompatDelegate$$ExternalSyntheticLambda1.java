package androidx.appcompat.app;

import android.content.Context;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppCompatDelegate$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AppCompatDelegate$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                AppCompatDelegate.syncRequestedAndStoredLocales((Context) obj);
                break;
            default:
                BarcodeCountView.b((BarcodeCountView) obj);
                break;
        }
    }
}
