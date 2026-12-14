package androidx.compose.animation.core;

import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListDocumentClassificationJobsRequest;
import com.amazon.lastmile.mobile.network.ble.ServiceBuilder;
import com.amazon.lastmile.mobile.network.ble.transport.BleTransport;
import com.amazon.rabbit.android.data.deg.StopTimeWindowEnrichmentDaoImpl;
import com.amazon.rabbit.android.inappreporting.domain.DpMissingCartFlow;
import com.amazon.rabbit.android.inappreporting.domain.TranscriptItem;
import com.amazon.rabbit.android.presentation.wayfinding.substopselection.shim.SubstopSelectionShimRouter;
import com.amazon.rabbit.android.presentation.wayfinding.substopselection.shim.SubstopSelectionShimViewState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimationKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AnimationKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AnimationKt.createAnimation$lambda$1((AnimationVector) obj);
            case 1:
                return ComprehendClient.listDocumentClassificationJobs$lambda$2((ListDocumentClassificationJobsRequest.Builder) obj);
            case 2:
                return BleTransport.startService$lambda$0((ServiceBuilder) obj);
            case 3:
                return StopTimeWindowEnrichmentDaoImpl.getStopTimeWindowEnrichments$lambda$2$0$0((String) obj);
            case 4:
                return Boolean.valueOf(DpMissingCartFlow.enter$lambda$1((TranscriptItem) obj));
            default:
                return SubstopSelectionShimRouter.onBind$lambda$0((SubstopSelectionShimViewState) obj);
        }
    }
}
