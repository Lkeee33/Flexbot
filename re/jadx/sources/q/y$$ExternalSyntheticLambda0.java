package q;

import coil3.network.CacheStrategy;
import com.amazon.geo.routingv2.util.AmazonRoutingModule;
import com.amazon.lastmile.geospatial.poi.models.NavigationStopReason;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.android.scanner.gating.ARScannerDialUpRemoteConfig;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.groceryrouteassignment.gating.GroceryRouteAssignmentGatingManagerImpl;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.safeguard.speeding.Speeding;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class y$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ y$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return y.a();
            case 1:
                return CacheStrategy.DEFAULT;
            case 2:
                return AmazonRoutingModule.routeStore_delegate$lambda$0();
            case 3:
                return NavigationStopReason._init_$_anonymous_();
            case 4:
                return ItineraryUpdate._childSerializers$_anonymous_();
            case 5:
                return AutoAssignWaitForRoutePreparedInteractor.routeIsReady$lambda$4();
            case 6:
                return ARScannerDialUpRemoteConfig._childSerializers$_anonymous_();
            case 7:
                return String0_commonMainKt.AVI_modal_scanner_drive_now_sub_delegate$lambda$0();
            case 8:
                return GroceryRouteAssignmentGatingManagerImpl.isCurrentScheduleForGrocery$lambda$2$0();
            case 9:
                return HTTPURLConnectionSigner._init_$lambda$8();
            case 10:
                return Speeding._childSerializers$_anonymous_$0();
            default:
                return JsonElementSerializer.descriptor$lambda$5$lambda$2();
        }
    }
}
