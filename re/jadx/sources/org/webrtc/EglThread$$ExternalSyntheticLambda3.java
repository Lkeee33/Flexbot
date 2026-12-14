package org.webrtc;

import androidx.room.QueryInterceptorDatabase;
import com.amazon.rabbit.android.presentation.arrivalscan.ArrivalScanActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class EglThread$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ EglThread$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((EglThread) obj).lambda$onRenderWindowClose$3();
                break;
            case 1:
                QueryInterceptorDatabase.beginTransactionWithListener$lambda$2((QueryInterceptorDatabase) obj);
                break;
            case 2:
                ((ArrivalScanActivity) obj).showPendingPackagesModal();
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
