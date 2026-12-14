package androidx.compose.ui.text;

import aws.sdk.kotlin.services.textract.TextractClient;
import aws.sdk.kotlin.services.textract.model.ListAdaptersRequest;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ProductDetails;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2.ExchangeConsolidatedSummaryPhase2Formatter;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.selfie.video_capture.LocalVideoCaptureRenderer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda43 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda43(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.OffsetSaver$lambda$1(obj);
            case 1:
                return TextractClient.listAdapters$lambda$1((ListAdaptersRequest.Builder) obj);
            case 2:
                return ExchangeConsolidatedSummaryPhase2Formatter.attributeConfig$lambda$8((ProductDetails) obj);
            default:
                return LocalVideoCaptureRenderer.renderFinalizeVideoCapture$lambda$7$lambda$6((WorkflowAction.Updater) obj);
        }
    }
}
