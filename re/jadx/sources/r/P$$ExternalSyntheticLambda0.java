package r;

import coil3.util.ServiceLoaderComponentRegistry;
import com.amazon.eva.core.config.secsv2.model.SecsV2Configuration;
import com.amazon.geo.mapsv2.internal.mapbox.MapViewDelegate;
import com.amazon.geospatial.itinerary.model.Address;
import com.amazon.lastmile.incidentreport.models.AlertType;
import com.amazon.majixplatform.internal.mapbox.PathHelper;
import com.amazon.maps.visualnav.poi.PoiManagerImpl;
import com.amazon.mobile.attestation.AttestationHttpInterceptorKt;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanRouter;
import com.amazon.rabbit.dvic.kmp.contract.VehicleStatusResult;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class P$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ P$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zUseV2Layer_delegate$lambda$0;
        switch (this.$r8$classId) {
            case 0:
                return P.a();
            case 1:
                return ServiceLoaderComponentRegistry.fetchers_delegate$lambda$0();
            case 2:
                return SecsV2Configuration._childSerializers$_anonymous_();
            case 3:
                zUseV2Layer_delegate$lambda$0 = MapViewDelegate.useV2Layer_delegate$lambda$0();
                break;
            case 4:
                return Address._childSerializers$_anonymous_();
            case 5:
                return AlertType._init_$_anonymous_();
            case 6:
                return PathHelper.INSTANCE;
            case 7:
                return PoiManagerImpl.unlockFuelCardForPoi$lambda$2();
            case 8:
                zUseV2Layer_delegate$lambda$0 = AttestationHttpInterceptorKt.AttestationHttpInterceptor$lambda$0();
                break;
            case 9:
                return LHYScanRouter.handleDataLoadedHandled$lambda$3();
            case 10:
                return VehicleStatusResult._childSerializers$_anonymous_();
            default:
                return String0_commonMainKt.invalid_vin_scan_alert_message_normal_delegate$lambda$0();
        }
        return Boolean.valueOf(zUseV2Layer_delegate$lambda$0);
    }
}
