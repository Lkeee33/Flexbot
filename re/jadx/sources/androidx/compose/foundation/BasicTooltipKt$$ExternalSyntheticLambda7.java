package androidx.compose.foundation;

import com.amazon.lastmile.mobile.workflow.Workflow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ BasicTooltipKt$$ExternalSyntheticLambda7(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return BasicTooltipKt.TooltipPopup$lambda$0$0((BasicTooltipState) this.f$0, (CoroutineScope) this.f$1);
            default:
                return Workflow.finish_bjn95JY$lambda$0((Ref$IntRef) this.f$0, (Workflow) this.f$1);
        }
    }
}
