package s;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopSpeedingNotification;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.routepause.models.RoutePauseState;
import com.amazon.maps.visualnav.poi.PoiMapRenderer;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class C$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ C$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C.a();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassActivityRuleValid$lambda$6());
            case 2:
                return AtStopSpeedingNotification._childSerializers$_anonymous_$0();
            case 3:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_onDutySessionScopedInstances_$lambda$2$9();
            case 4:
                return RoutePauseState._childSerializers$_anonymous_();
            case 5:
                return PoiMapRenderer.clearAllPoiMarkers$lambda$0();
            case 6:
                return GroceryRouteAutoAssignRequirement.executeRouteAssignmentCompletionTasks$lambda$1();
            case 7:
                return String1_commonMainKt.rescan_driver_not_dot_compliant_message_delegate$lambda$0();
            case 8:
                return Unit.INSTANCE;
            default:
                return ImageResourcesKt.getEmptyImageBitmap();
        }
    }
}
