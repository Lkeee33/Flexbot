package androidx.compose.material;

import com.amazon.majixplatform.metrics.MetricRecorder;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.android.data.sync.override.OverrideItineraryRefreshSyncIntervalDataStore;
import com.amazon.rabbit.android.onroad.core.reasoncodeguardrails.ReasonCodeGuardrailsConfigModel;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShapesKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ShapesKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ShapesKt.LocalShapes$lambda$0();
            case 1:
                return MetricRecorder.memInfo_delegate$lambda$0();
            case 2:
                return MediaAnnotationController.setupShapeButtons$lambda$4();
            case 3:
                return OverrideItineraryRefreshSyncIntervalDataStore.clear$lambda$0();
            case 4:
                return ReasonCodeGuardrailsConfigModel.Criteria._childSerializers$_anonymous_();
            case 5:
                return AutoAssignWaitForRoutePreparedInteractor.stopQueryingItinerary$lambda$0();
            case 6:
                return String0_commonMainKt.dot_repairs_not_made_delegate$lambda$0();
            case 7:
                return Unit.INSTANCE;
            case 8:
                return HTTPURLConnectionSigner.recordStage$lambda$0();
            case 9:
                return ContextualNavigationPointsManagerV3.clearOnPathSafetyCues$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Geo.GeofenceCollections._childSerializers$_anonymous_();
        }
    }
}
