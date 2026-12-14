package r;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import aws.sdk.kotlin.runtime.auth.credentials.StsWebIdentityCredentialsProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSignViolationNotification;
import com.amazon.geospatial.itinerary.model.StopType;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.poi.maps.PoiSearchServiceMapLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class x$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ x$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3732x.a();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitPairRuleBuilderLevel1Valid$lambda$10());
            case 2:
                return StsWebIdentityCredentialsProvider.resolve$lambda$0();
            case 3:
                return AtStopNetradyneSignViolationNotification._childSerializers$_anonymous_();
            case 4:
                return StopType._init_$_anonymous_();
            case 5:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_$1();
            case 6:
                return GroceryRouteAutoAssignRequirement.mustFetchAwfRequirement$lambda$2();
            case 7:
                return Unit.INSTANCE;
            case 8:
                return String0_commonMainKt.pre_trip_inspection_navi_title_delegate$lambda$0();
            default:
                return PoiSearchServiceMapLoader.clusterIcon_delegate$lambda$0();
        }
    }
}
