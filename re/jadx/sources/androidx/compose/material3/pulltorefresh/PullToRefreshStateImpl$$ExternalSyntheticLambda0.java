package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.saveable.SaverScope;
import com.withpersona.sdk2.inquiry.selfie.SelfieReviewCapturesRunner;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class PullToRefreshStateImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PullToRefreshStateImpl$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return PullToRefreshStateImpl.Saver$lambda$0((SaverScope) obj, (PullToRefreshStateImpl) obj2);
            default:
                return Boolean.valueOf(SelfieReviewCapturesRunner.SelfieImageAdapter.adapterHelper$lambda$0((SelfieReviewCapturesRunner.SelfieImageAdapter.SelfieItem) obj, (SelfieReviewCapturesRunner.SelfieImageAdapter.SelfieItem) obj2));
        }
    }
}
