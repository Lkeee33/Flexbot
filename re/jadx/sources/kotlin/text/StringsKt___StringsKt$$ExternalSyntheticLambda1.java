package kotlin.text;

import androidx.compose.material3.AppBarKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.sdk.kotlin.runtime.auth.credentials.internal.sso.auth.SsoAuthSchemeParameters;
import com.amazon.geospatial.itinerary.persistence.GeofenceSerializer;
import com.amazon.rabbit.lmp.earnings.data.EarningsSummaryDataProvider;
import com.amazon.rabbit.lmp.earnings.gateway.models.GetProviderEarningsSummaryResponse;
import com.amazon.rabbit.platform.data.SQLDatabaseStorageImpl;
import com.squareup.workflow1.WorkflowAction;
import com.swmansion.rnscreens.ScreenFragmentWrapper;
import com.swmansion.rnscreens.ScreenStack;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class StringsKt___StringsKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StringsKt___StringsKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return StringsKt___StringsKt.windowedSequence$lambda$0$StringsKt___StringsKt((CharSequence) obj);
            case 1:
                return AppBarKt.TopAppBarLayout_lyUyIHI$lambda$51$lambda$46$lambda$45((SemanticsPropertyReceiver) obj);
            case 2:
                return SsoAuthSchemeParameters.copy$lambda$3((SsoAuthSchemeParameters.Builder) obj);
            case 3:
                return GeofenceSerializer.coordinatesToPolygonWkt$lambda$0((List) obj);
            case 4:
                return EarningsSummaryDataProvider.loadFromBelize$lambda$0((GetProviderEarningsSummaryResponse) obj);
            case 5:
                return Boolean.valueOf(SQLDatabaseStorageImpl.unregisterEntityChangeListener$lambda$0$1((Map.Entry) obj));
            case 6:
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$5$8((ScreenFragmentWrapper) obj));
            default:
                return DocumentWorkflow.run$lambda$56$lambda$55((WorkflowAction.Updater) obj);
        }
    }
}
