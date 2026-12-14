package coil3.request;

import coil3.transform.Transformation;
import com.amazon.flex.scheduling.map.internal.SchedulingMapController;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsView;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsViewState;
import com.amazon.rabbit.onroad.workflow.StopExecutionFilterSelectedFulfillmentDataWorkflowV2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ImageRequestsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ImageRequestsKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return ImageRequestsKt.transformations$lambda$1$lambda$0((Ref$IntRef) obj2, (Transformation) obj);
            case 1:
                return OfferDetailsView.render$lambda$3((OfferDetailsViewState.RenderMapPolygon) obj2, (SchedulingMapController) obj);
            default:
                return StopExecutionFilterSelectedFulfillmentDataWorkflowV2.SetSelectedFulfillmentsFilterInput.after$lambda$0(obj2, obj);
        }
    }
}
