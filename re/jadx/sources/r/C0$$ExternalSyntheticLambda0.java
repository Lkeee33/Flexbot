package r;

import com.amazon.geo.mapsv2.internal.mapbox.MapDelegate;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.rabbit.android.lasthundredyards.presentation.gather.GatherPackagesRouter;
import com.amazon.rabbit.dvic.kmp.contract.LoadingScreenTaskResult;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbitjj.handoff.HandoffCheckpoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class C0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ C0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C0.a();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Boolean.valueOf(MapDelegate.useV2Layer_delegate$lambda$0());
            case 3:
                return ItineraryUpdate._childSerializers$_anonymous_$11();
            case 4:
                return GatherPackagesRouter.handleStopDataLoaded$lambda$1();
            case 5:
                return LoadingScreenTaskResult._childSerializers$_anonymous_();
            case 6:
                return String0_commonMainKt.AVI_modal_scanner_not_working_main_delegate$lambda$0();
            default:
                return HandoffCheckpoint._childSerializers$_anonymous_();
        }
    }
}
