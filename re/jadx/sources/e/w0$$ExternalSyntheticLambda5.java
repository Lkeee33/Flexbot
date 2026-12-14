package e;

import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.QuestionMetaData;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.platform.messagequeue.DurableMessageQueue;
import com.amazon.visualnav.internal.ui.camera.NavigationCameraV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long jCurrentTimeMillis;
        switch (this.$r8$classId) {
            case 0:
                return C3352w0.d();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_minervaAnalyticsClientFactory_$lambda$0$1$0$0();
            case 3:
                return QuestionMetaData._childSerializers$_anonymous_$3();
            case 4:
                return InjectRabbitAppComponent._get_configRefreshOrchestrator_$lambda$0$5();
            case 5:
                jCurrentTimeMillis = System.currentTimeMillis();
                break;
            case 6:
                return Drawable0_commonMainKt.meridian_info_delegate$lambda$0();
            case 7:
                return Unit.INSTANCE;
            case 8:
                jCurrentTimeMillis = DurableMessageQueue._init_$lambda$0();
                break;
            default:
                return NavigationCameraV2.showRouteOverview$lambda$2();
        }
        return Long.valueOf(jCurrentTimeMillis);
    }
}
