package r;

import aws.smithy.kotlin.runtime.http.engine.okhttp.StreamingRequestBody;
import com.amazon.eva.core.config.secsv2.model.AttributeValueUnion;
import com.amazon.geospatial.boundingpolygon.RouteAlignedBoundingBox;
import com.amazon.lastmile.itinerary.service.models.ItineraryUpdate;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.mobile.attestation.AndroidKeyStore;
import com.amazon.rabbit.android.geofence.geofencemap.GeofenceMapRouter;
import com.amazon.rabbit.dvic.kmp.contract.VehicleInspectionContract;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbitjj.handoff.ScanEventEntry;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class O0$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ O0$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return O0.b();
            case 1:
                return StreamingRequestBody.writeTo$lambda$1();
            case 2:
                return AttributeValueUnion.Arr._childSerializers$_anonymous_();
            case 3:
                return RouteAlignedBoundingBox.Companion.containing$lambda$1();
            case 4:
                return ItineraryUpdate._childSerializers$_anonymous_$0();
            case 5:
                return MajixPlatformModule.texMexInfoProvider_delegate$lambda$0();
            case 6:
                return AndroidKeyStore.keyStore_delegate$lambda$0();
            case 7:
                return GeofenceMapRouter.buildStopDetailRouter$lambda$2();
            case 8:
                return VehicleInspectionContract._childSerializers$_anonymous_$0();
            case 9:
                return String0_commonMainKt.enforcement_speeding_banner_label_delegate$lambda$0();
            default:
                return ScanEventEntry._childSerializers$_anonymous_();
        }
    }
}
