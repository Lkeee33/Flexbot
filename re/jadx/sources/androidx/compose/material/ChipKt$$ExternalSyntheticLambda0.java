package androidx.compose.material;

import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.rabbit.flexOnboardingRabbitAndroid.bridge.OnboardingBridgeCoordinator;
import com.amazon.rabbit.olsen.impl.JsonRpcFrameKt;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.governmentid.GovernmentIdWorkflowUtilsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ChipKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChipKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ChipKt.FilterChip$lambda$0$0((SemanticsPropertyReceiver) obj);
            case 1:
                return BasicTextFieldKt.BasicTextField$lambda$26$0((TextLayoutResult) obj);
            case 2:
                return ItineraryQueries.removeWorkflowConstruct$lambda$1((Function1) obj);
            case 3:
                return OnboardingBridgeCoordinator._init_$lambda$0(((Boolean) obj).booleanValue());
            case 4:
                return JsonRpcFrameKt.jsonRpcFormat_delegate$lambda$0$0$0$0$0((String) obj);
            default:
                return GovernmentIdWorkflowUtilsKt.withRequestAudioPermissionsIfNeeded$lambda$7$lambda$6$lambda$5((WorkflowAction.Updater) obj);
        }
    }
}
