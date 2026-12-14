package r;

import androidx.compose.ui.tooling.animation.clock.InfiniteTransitionClock;
import aws.sdk.kotlin.runtime.auth.credentials.StsAssumeRoleCredentialsProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneRollingStopNotification;
import com.amazon.geospatial.itinerary.model.PolygonFeatureType;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.incidentreport.models.SubIncidentType;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.MapConsumerV3;
import kotlin.jvm.functions.Function0;
import kotlin.text.CharDirectionality;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class r$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ r$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return r.a();
            case 1:
                return Long.valueOf(InfiniteTransitionClock._init_$lambda$0());
            case 2:
                return StsAssumeRoleCredentialsProvider.resolve$lambda$0();
            case 3:
                return AtStopNetradyneRollingStopNotification._childSerializers$_anonymous_();
            case 4:
                return PolygonFeatureType._init_$_anonymous_();
            case 5:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_elapsedTimeClock_$lambda$0();
            case 6:
                return SubIncidentType._init_$_anonymous_();
            case 7:
                return String0_commonMainKt.post_trip_inspection_navi_message_delegate$lambda$0();
            case 8:
                return MapConsumerV3.drawTrip$lambda$0();
            default:
                return CharDirectionality.directionalityMap_delegate$lambda$0();
        }
    }
}
