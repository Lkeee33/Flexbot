package r;

import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneFollowingDistanceNotification;
import com.amazon.geospatial.itinerary.model.AddressDetails;
import com.amazon.lastmile.incidentreport.models.InjuryType;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.lapin.stringservice.ParameterizedListString;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class f$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ f$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3696f.a();
            case 1:
                return AtStopNetradyneFollowingDistanceNotification._childSerializers$_anonymous_$0();
            case 2:
                return AddressDetails._childSerializers$_anonymous_$1();
            case 3:
                return InjuryType._init_$_anonymous_();
            case 4:
                return MajixPlatformModule.featureFlagging_delegate$lambda$0();
            case 5:
                return String0_commonMainKt.paper_inspection_pre_trip_delegate$lambda$0();
            default:
                return ParameterizedListString._childSerializers$_anonymous_$0();
        }
    }
}
