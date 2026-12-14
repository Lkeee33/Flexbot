package androidx.lifecycle;

import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerActivity;
import com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DispatchQueue$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DispatchQueue$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((DispatchQueue) this.f$0).enqueue((Runnable) this.f$1);
                break;
            default:
                GuidedNonAmazonLockerActivity.scheduleDeferredNavigation$lambda$0((GuidedNonAmazonLockerActivity) this.f$0, (GuidedNonAmazonLockerWorkflowStep) this.f$1);
                break;
        }
    }
}
