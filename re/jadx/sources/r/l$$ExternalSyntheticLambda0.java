package r;

import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneRoadsideParkingNotification;
import com.amazon.geospatial.itinerary.model.Itinerary;
import com.amazon.lastmile.incidentreport.models.PhotoResult;
import com.amazon.maps.visualnav.poi.PoiManagerImpl;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.lapin.stringservice.ParameterizedString;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class l$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ l$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3708l.a();
            case 1:
                return AtStopNetradyneRoadsideParkingNotification._childSerializers$_anonymous_();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return Itinerary._childSerializers$_anonymous_$0();
            case 4:
                return PhotoResult._childSerializers$_anonymous_();
            case 5:
                return PoiManagerImpl.attachMapListeners$lambda$0();
            case 6:
                return String0_commonMainKt.post_trip_inspection_navi_button_delegate$lambda$0();
            default:
                return ParameterizedString._childSerializers$_anonymous_$1();
        }
    }
}
