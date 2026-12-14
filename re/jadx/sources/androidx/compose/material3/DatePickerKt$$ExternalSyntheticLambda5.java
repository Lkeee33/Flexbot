package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.amazon.lastmile.mobile.workflow.WorkflowComposableKt;
import com.amazon.rabbit.android.business.businesshours.BusinessHoursPhotoCaptureView;
import com.amazon.rabbit.geostudio.diagnostics.GeoStudioContextLog;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class DatePickerKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DatePickerKt$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DatePickerKt.DateEntryContainer_au3_HiA$lambda$8$lambda$7((SemanticsPropertyReceiver) obj);
            case 1:
                return Integer.valueOf(WorkflowComposableKt.WorkflowComposable$lambda$6$0$1(((Integer) obj).intValue()));
            case 2:
                return BusinessHoursPhotoCaptureView._init_$lambda$1((Iterable) obj);
            default:
                return GeoStudioContextLog.stopStatusCounts$lambda$2((Map.Entry) obj);
        }
    }
}
