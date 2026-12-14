package aws.smithy.kotlin.runtime.time;

import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ParserCombinatorsKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ParserCombinatorsKt$$ExternalSyntheticLambda10(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return ParserCombinatorsKt.optionalOr$lambda$13(obj2, obj);
            default:
                return StopExecutionWorkflowV6Enhanced.PassWorkflowResult.after$lambda$0(obj2, obj);
        }
    }
}
