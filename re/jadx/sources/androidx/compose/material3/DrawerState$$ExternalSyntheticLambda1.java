package androidx.compose.material3;

import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import aws.smithy.kotlin.runtime.serde.json.JsonDeserializer;
import com.amazon.bivis.connectivity.ditto.DittoManagerImpl;
import com.amazon.rabbit.android.data.deg.ItineraryDaoImpl;
import com.amazon.rabbit.android.presentation.biometrics.sentinel.nonBlocking.SentinelNonBlockingRouter;
import com.amazon.rabbit.remoteconfig.evaluator.SimpleBooleanEvaluator;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class DrawerState$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DrawerState$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(DrawerState.anchoredDraggableState$lambda$1(((Float) obj).floatValue()));
            case 1:
                return Float.valueOf(AnchoredDraggableKt.GetOrNan$lambda$0(((Integer) obj).intValue()));
            case 2:
                return Double.valueOf(JsonDeserializer.deserializeDouble$lambda$4((String) obj));
            case 3:
                return DittoManagerImpl.markSafeToEvict$lambda$0((String) obj);
            case 4:
                return ItineraryDaoImpl.updateFailedActionsWithRetry$lambda$0$1((Map.Entry) obj);
            case 5:
                return SentinelNonBlockingRouter.onAttach$lambda$0((Unit) obj);
            case 6:
                return SimpleBooleanEvaluator.json$lambda$0((JsonBuilder) obj);
            default:
                return SelfieWorkflow.renderCaptureTransition$lambda$85$lambda$84((WorkflowAction.Updater) obj);
        }
    }
}
