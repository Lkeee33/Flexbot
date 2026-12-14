package kotlinx.coroutines.internal;

import androidx.compose.runtime.SnapshotMutableDoubleStateImpl;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.amazon.rabbit.unifiedpickups.presentation.productdetails.ProductDetailsEvent;
import com.amazon.rabbit.unifiedpickups.presentation.productdetails.ProductDetailsRowViewHolder;
import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class ExceptionsConstructorKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ExceptionsConstructorKt$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return ExceptionsConstructorKt.createConstructor$lambda$7$lambda$6((Constructor) obj2, (Throwable) obj);
            case 1:
                return SnapshotMutableDoubleStateImpl.component2$lambda$0((SnapshotMutableDoubleStateImpl) obj2, ((Double) obj).doubleValue());
            case 2:
                return StopExecutionWorkflowV6Enhanced.RecordFulfillmentInfoMetrics.before$lambda$0((StopExecutionWorkflowV6Enhanced.RecordFulfillmentInfoMetrics) obj2, (JsonObjectBuilder) obj);
            default:
                return ProductDetailsRowViewHolder.itemAdapter$lambda$0((ProductDetailsRowViewHolder) obj2, (ProductDetailsEvent.Outcome) obj);
        }
    }
}
