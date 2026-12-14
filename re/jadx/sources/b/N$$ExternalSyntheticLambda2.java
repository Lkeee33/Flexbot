package b;

import android.os.SystemClock;
import aws.smithy.kotlin.runtime.auth.awscredentials.CachedCredentialsProvider;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.RouteInjectionStatus;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.String0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class N$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ N$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return N.c();
            case 1:
                return CachedCredentialsProvider.AnonymousClass3.invokeSuspend$lambda$0();
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$13$2();
            case 3:
                return RouteInjectionStatus._init_$_anonymous_();
            case 4:
                return LocationSystemStatusManager.locationSystemStatusListeners_delegate$lambda$0();
            case 5:
                return Unit.INSTANCE;
            case 6:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 7:
                return Drawable0_commonMainKt.ic_dvcr_driver_side_two_wheeler_delegate$lambda$0();
            case 8:
                return String0_commonMainKt.emergency_help_delegate$lambda$0();
            default:
                return g.G.a();
        }
    }
}
