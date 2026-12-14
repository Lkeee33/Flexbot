package androidx.compose.foundation.lazy.staggeredgrid;

import com.amazon.rabbit.onroad.workflow.StopExecutionPrepareViewSummaryInputWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyStaggeredGridIntervalContent$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LazyStaggeredGridIntervalContent$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LazyStaggeredGridIntervalContent.item$lambda$0$0(this.f$0, ((Integer) obj).intValue());
            default:
                return StopExecutionPrepareViewSummaryInputWorkflow.SuccessfulPickupStopInput.after$lambda$0(this.f$0, obj);
        }
    }
}
