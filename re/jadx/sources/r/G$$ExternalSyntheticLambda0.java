package r;

import androidx.compose.runtime.tooling.InspectionTablesKt;
import com.amazon.geo.mapsv2.internal.mapbox.MapDelegate;
import com.amazon.geospatial.boundingpolygon.CorridorRouteAlignedBoundingBox;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.android.accesspoints.presentation.scancoreblelockerspackage.ScanCoreBlePackageInteractor;
import com.amazon.rabbit.android.lasthundredyards.presentation.gather.GatherPackagesRouter;
import com.amazon.rabbit.dvic.kmp.contract.PaperInspectionResult;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbitjj.handoff.HandoffCheckpoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class G$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ G$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return G.a();
            case 1:
                return InspectionTablesKt.LocalInspectionTables$lambda$0();
            case 2:
                return MapDelegate._get_userLocationDrawableOptions_$lambda$0$0();
            case 3:
                return CorridorRouteAlignedBoundingBox.Companion.computeMinimumAreaRectangle$lambda$0();
            case 4:
                return ItineraryUpdate._childSerializers$_anonymous_$13();
            case 5:
                return MajixPlatformModule.firehoseRecorder_delegate$lambda$0();
            case 6:
                return ScanCoreBlePackageInteractor._init_$lambda$0();
            case 7:
                return Unit.INSTANCE;
            case 8:
                return GatherPackagesRouter.handleStopDataLoaded$lambda$3();
            case 9:
                return PaperInspectionResult._childSerializers$_anonymous_();
            case 10:
                return String0_commonMainKt.enforcement_ftux_driver_feedback_title_delegate$lambda$0();
            case 11:
                return HandoffCheckpoint._childSerializers$_anonymous_$1();
            default:
                return i.d0.b();
        }
    }
}
