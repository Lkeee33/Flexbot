package androidx.compose.foundation;

import androidx.compose.material3.ModalWideNavigationRailState;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.window.embedding.EmbeddingBackend;
import com.amazon.geostudiogam.auth.GeoStudioGamAuthSchemeParameters;
import com.amazon.lastmile.incidentreport.models.IncidentReportModelsKt;
import com.amazon.rabbit.android.delivery.util.RiseConfigUtils;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProgressSemanticsKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ProgressSemanticsKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ProgressSemanticsKt.progressSemantics$lambda$1((SemanticsPropertyReceiver) obj);
            case 1:
                return Float.valueOf(ModalWideNavigationRailState.anchoredDraggableState$lambda$0(((Float) obj).floatValue()));
            case 2:
                return EmbeddingBackend.Companion.reset$lambda$1((EmbeddingBackend) obj);
            case 3:
                return GeoStudioGamAuthSchemeParameters.copy$lambda$0((GeoStudioGamAuthSchemeParameters.Builder) obj);
            case 4:
                return IncidentReportModelsKt.encodeToString$lambda$0((JsonBuilder) obj);
            default:
                return RiseConfigUtils.getRiseReasonCodeOptions$lambda$0$0((List) obj);
        }
    }
}
