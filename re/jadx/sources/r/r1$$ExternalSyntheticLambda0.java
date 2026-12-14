package r;

import androidx.compose.foundation.text.selection.DefaultTextSelectionColors_androidKt;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneRollingStopNotification;
import com.amazon.geospatial.itinerary.model.Stop;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyAlertV1Request;
import com.amazon.maps.visualnav.poi.PoiManagerImpl;
import com.amazon.rabbit.activityhub.standingsV3.recordkeeping.RequestRecordStatusProvider;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class r1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ r1$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return EnumsKt.createSimpleEnumSerializer("com.iloq.sdk.plus.internal.network.response.UserState", r1.values());
            case 1:
                return DefaultTextSelectionColors_androidKt.getDefaultTextSelectionColors();
            case 2:
                return AtStopNetradyneRollingStopNotification._childSerializers$_anonymous_$0();
            case 3:
                return Stop._childSerializers$_anonymous_();
            case 4:
                return SubmitDriverSafetyAlertV1Request._childSerializers$_anonymous_();
            case 5:
                return PoiManagerImpl.handleEvStationPoiSuccess$lambda$1("EV station POI request completed successfully, but no POIs matched given criteria");
            case 6:
                return RequestRecordStatusProvider.processResponseWithCurrentSnapshot$lambda$0();
            default:
                return String0_commonMainKt.post_trip_inspection_navi_title_delegate$lambda$0();
        }
    }
}
