package v;

import androidx.compose.runtime.retain.RetainedValuesStoreRegistryKt;
import com.amazon.geo.routingv2.elcamino.MapsRemoteConfigProviderImpl;
import com.amazon.lastmile.itinerary.models.bundles.ItineraryBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class i$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ i$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return i.c();
            case 1:
                return RetainedValuesStoreRegistryKt.retainRetainedValuesStoreRegistry$lambda$0$0();
            case 2:
                return MapsRemoteConfigProviderImpl.remoteConfig_delegate$lambda$0();
            case 3:
                return ItineraryBundle._childSerializers$_anonymous_();
            case 4:
                return String0_commonMainKt.d2v_vin_confirm_delegate$lambda$0();
            default:
                return ContextualNavigationPointsManager.drawSafetyCuesLayerLegacy$lambda$0$0$0$2$0();
        }
    }
}
