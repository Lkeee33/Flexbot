package androidx.compose.foundation.lazy.grid;

import com.amazon.rabbit.onroad.workflow.StopExecutionConsolidateAndSaveUpdatesWorkflowV4;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridIntervalContent$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LazyGridIntervalContent$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LazyGridIntervalContent.item$lambda$0$0(this.f$0, ((Integer) obj).intValue());
            default:
                return StopExecutionConsolidateAndSaveUpdatesWorkflowV4.FetchFulfillmentsFromDatabase.after$lambda$0(this.f$0, obj);
        }
    }
}
