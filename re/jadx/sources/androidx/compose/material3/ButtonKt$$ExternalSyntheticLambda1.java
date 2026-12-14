package androidx.compose.material3;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListSentimentDetectionJobsRequest;
import aws.smithy.kotlin.runtime.serde.json.JsonLexer;
import com.amazon.rabbit.android.data.deg.RecordItineraryActionsMetricsHelper;
import com.amazon.rabbit.doorstepservices.business.QuestionItem;
import com.amazon.rabbit.doorstepservices.business.exchange.calculation.CalculateEVCInteractor;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ButtonKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ButtonKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ButtonKt.Button$lambda$2$lambda$1((SemanticsPropertyReceiver) obj);
            case 1:
                return Boolean.valueOf(AnchoredDraggableState._init_$lambda$0(obj));
            case 2:
                return ComprehendClient.listSentimentDetectionJobs$lambda$14((ListSentimentDetectionJobsRequest.Builder) obj);
            case 3:
                return JsonLexer.readName$lambda$9((List) obj);
            case 4:
                return Boolean.valueOf(RecordItineraryActionsMetricsHelper.loadAllItineraryActions$lambda$1((List) obj));
            default:
                return Boolean.valueOf(CalculateEVCInteractor.getEligibleVCAmounts$lambda$0$2((QuestionItem) obj));
        }
    }
}
