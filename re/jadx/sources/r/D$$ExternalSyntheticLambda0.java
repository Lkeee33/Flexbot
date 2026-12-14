package r;

import androidx.compose.runtime.tooling.CompositionErrorContextKt;
import com.amazon.geo.mapsv2.internal.mapbox.MapDelegate;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.maps.visualnav.poi.PoiManagerImpl;
import com.amazon.rabbit.android.lasthundredyards.presentation.gather.GatherPackagesRouter;
import com.amazon.rabbit.dvic.kmp.contract.NetworkCheckStatus;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbitjj.handoff.HandoffCheckpoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class D$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ D$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return D.a();
            case 1:
                return CompositionErrorContextKt.LocalCompositionErrorContext$lambda$0();
            case 2:
                return Boolean.valueOf(MapDelegate.showBuildingEntrancesFromStopEntity_delegate$lambda$0());
            case 3:
                return ItineraryUpdate._childSerializers$_anonymous_$12();
            case 4:
                return MajixPlatformModule.credentialsProvider_delegate$lambda$0();
            case 5:
                return PoiManagerImpl.getVinOverride$lambda$1();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return GatherPackagesRouter.handleStopDataLoaded$lambda$2();
            case 8:
                return NetworkCheckStatus._init_$_anonymous_();
            case 9:
                return String0_commonMainKt.enforcement_ftux_driver_feedback_description_delegate$lambda$0();
            case 10:
                return HandoffCheckpoint._childSerializers$_anonymous_$0();
            default:
                return i.d0.a();
        }
    }
}
