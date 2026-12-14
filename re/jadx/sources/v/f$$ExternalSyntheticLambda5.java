package v;

import androidx.compose.material3.InteractiveComponentSizeKt;
import com.amazon.geo.routing.GranTorinoInitializer;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import com.amplifyframework.util.AmplifyHttp;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class f$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ f$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return f.b();
            case 1:
                return Boolean.valueOf(InteractiveComponentSizeKt.LocalMinimumInteractiveComponentEnforcement$lambda$0());
            case 2:
                return GranTorinoInitializer.routeStore_delegate$lambda$0();
            case 3:
                return FulfillmentBundle._childSerializers$_anonymous_();
            case 4:
                return String0_commonMainKt.d2v_on_duty_notification_delegate$lambda$0();
            case 5:
                return ContextualNavigationPointsManager.clearFreeDrivingSafetyCuesOptimized$lambda$1();
            default:
                return AmplifyHttp.availableVersion_delegate$lambda$0();
        }
    }
}
