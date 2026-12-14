package androidx.room;

import android.webkit.PermissionRequest;
import com.amazon.rabbit.android.presentation.onboarding.pages.OnboardingWebFragment;
import com.withpersona.sdk2.inquiry.selfie.view.Pi2CircleMaskView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class QueryInterceptorDatabase$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ QueryInterceptorDatabase$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                QueryInterceptorDatabase.endTransaction$lambda$4((QueryInterceptorDatabase) obj);
                break;
            case 1:
                OnboardingWebFragment.AnonymousClass2.onPermissionRequest$lambda$0((PermissionRequest) obj);
                break;
            default:
                Pi2CircleMaskView.close$lambda$5$lambda$4((Function0) obj);
                break;
        }
    }
}
