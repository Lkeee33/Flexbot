package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TimePickerKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ TimePickerKt$$ExternalSyntheticLambda5(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return TimePickerKt.TimePickerTextField_1vLObsk$lambda$92$lambda$89$lambda$88$lambda$87(str, (SemanticsPropertyReceiver) obj);
            default:
                return DocumentWorkflow.AnonymousClass4.invokeSuspend$lambda$0(str, (WorkflowAction.Updater) obj);
        }
    }
}
