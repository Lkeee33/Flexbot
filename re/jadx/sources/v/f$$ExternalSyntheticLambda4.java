package v;

import com.amazon.geo.routing.GranTorinoInitializer;
import com.amazon.lastmile.itinerary.models.bundles.AddressBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.olsen.impl.JsonRpcFrame;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import g.C3362b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class f$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ f$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return f.c();
            case 1:
                return GranTorinoInitializer.navAccessoryUXManager_delegate$lambda$0();
            case 2:
                return AddressBundle._childSerializers$_anonymous_();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return String0_commonMainKt.d2v_link_identify_vehicle_delegate$lambda$0();
            case 5:
                return JsonRpcFrame._init_$_anonymous_();
            case 6:
                return ContextualNavigationPointsManager.clearFreeDrivingSafetyCuesOptimized$lambda$0();
            default:
                return C3362b0.d();
        }
    }
}
