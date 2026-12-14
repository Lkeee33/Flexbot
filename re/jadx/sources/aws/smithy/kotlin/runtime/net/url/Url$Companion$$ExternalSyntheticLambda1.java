package aws.smithy.kotlin.runtime.net.url;

import android.view.View;
import androidx.compose.foundation.contextmenu.ContextMenuGesturesKt;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.ui.geometry.Offset;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.rabbit.android.dagger.GatewaysDaggerModule;
import com.amazon.rabbit.android.shared.callsupport.CallSupportDialog;
import com.amazon.rabbit.onroad.workflow.StopExecutionPrepareViewSummaryInputWorkflow;
import com.amazon.rabbit.remoteconfig.dao.ConfigQueries;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.camera.CameraProperties;
import com.withpersona.sdk2.inquiry.selfie.SelfieV1UtilsKt;
import java.net.HttpURLConnection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Url$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Url$Companion$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return Url.Companion.parse$lambda$11$lambda$4$lambda$3((Url.Builder) obj2, (String) obj);
            case 1:
                return ContextMenuGesturesKt.contextMenuGestures$lambda$0((ContextMenuState) obj2, (Offset) obj);
            case 2:
                return GatewaysDaggerModule.lambda$providesHttpURLConnectionSigner$18((Set) obj2, (HttpURLConnection) obj);
            case 3:
                return CallSupportDialog._init_$lambda$0((CallSupportDialog) obj2, (View) obj);
            case 4:
                return StopExecutionPrepareViewSummaryInputWorkflow.SuccessfulDeliveryAndPickupStopInput.after$lambda$0(obj2, obj);
            case 5:
                return ConfigQueries.upsertManifestVersion$lambda$0((String) obj2, (SqlPreparedStatement) obj);
            default:
                return SelfieV1UtilsKt.oldCreateCameraScreen$lambda$1$lambda$0((CameraProperties.FacingMode) obj2, (WorkflowAction.Updater) obj);
        }
    }
}
