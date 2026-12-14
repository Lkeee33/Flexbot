package r;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import aws.sdk.kotlin.runtime.auth.credentials.StsAssumeRoleCredentialsProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSeatbeltComplianceNotification;
import com.amazon.geospatial.itinerary.model.Stop;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: r.u0$$ExternalSyntheticLambda0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class C3727u0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ C3727u0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return EnumC3731w0.Companion.serializer();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitPairRuleBuilderLevel2Valid$lambda$24());
            case 2:
                return StsAssumeRoleCredentialsProvider.resolve$lambda$3();
            case 3:
                return AtStopNetradyneSeatbeltComplianceNotification._childSerializers$_anonymous_();
            case 4:
                return Stop._childSerializers$_anonymous_$0();
            case 5:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_onDutySessionScopedInstances_$lambda$2$0();
            case 6:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_();
            case 7:
                return GroceryRouteAutoAssignRequirement.launchEntryActivity$lambda$0();
            default:
                return String0_commonMainKt.pre_trip_inspection_navi_button_delegate$lambda$0();
        }
    }
}
