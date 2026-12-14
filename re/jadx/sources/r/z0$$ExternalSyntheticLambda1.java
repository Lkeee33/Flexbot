package r;

import aws.sdk.kotlin.runtime.auth.credentials.StsWebIdentityCredentialsProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSpeedingNotification;
import com.amazon.geospatial.itinerary.model.Substop;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcement;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.business.photostore.PhotoMetadata;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.MapConsumerV3;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class z0$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ z0$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3737z0.b();
            case 1:
                return StsWebIdentityCredentialsProvider.resolve$lambda$3();
            case 2:
                return AtStopNetradyneSpeedingNotification._childSerializers$_anonymous_();
            case 3:
                return Substop._childSerializers$_anonymous_$0();
            case 4:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_$3();
            case 5:
                return RoutePauseEnforcement._childSerializers$_anonymous_$0();
            case 6:
                return GroceryRouteAutoAssignRequirement.mustBeginRouteAssignmentFlow$lambda$1();
            case 7:
                return PhotoMetadata._childSerializers$_anonymous_();
            case 8:
                return String0_commonMainKt.recertify_default_message_delegate$lambda$0();
            default:
                return MapConsumerV3.drawAmbiguousPath$lambda$1();
        }
    }
}
