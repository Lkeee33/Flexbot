package androidx.activity.compose;

import androidx.compose.material.BackdropScaffoldKt;
import androidx.compose.material.BackdropValue;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListDatasetsRequest;
import aws.smithy.kotlin.runtime.serde.json.JsonLexer;
import com.amazon.rabbit.android.accessinformation.accessdialog.AccessDialogAnalyticsHandler;
import com.amazon.rabbit.doorstepservices.business.QuestionItem;
import com.amazon.rabbit.doorstepservices.business.exchange.calculation.CalculateEVCInteractor;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalActivityKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LocalActivityKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LocalActivityKt.LocalActivity$lambda$0((CompositionLocalAccessorScope) obj);
            case 1:
                return Boolean.valueOf(BackdropScaffoldKt.rememberBackdropScaffoldState$lambda$0$0((BackdropValue) obj));
            case 2:
                return ComprehendClient.listDatasets$lambda$1((ListDatasetsRequest.Builder) obj);
            case 3:
                return JsonLexer.endObject$lambda$5((List) obj);
            case 4:
                return AccessDialogAnalyticsHandler.enrichDialogMetricWithComposition$lambda$0$1((Map.Entry) obj);
            default:
                return Boolean.valueOf(CalculateEVCInteractor.getEligibleVCAmounts$lambda$0$1((QuestionItem) obj));
        }
    }
}
