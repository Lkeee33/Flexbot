package e;

import com.amazon.lastmile.itinerary.models.FulfillmentUpdate;
import com.amazon.lastmile.itinerary.models.QuestionMetaData;
import com.amazon.location.intelligence.LocationIntelligenceImpl;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3352w0.g();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return FulfillmentUpdate._childSerializers$_anonymous_$0();
            case 3:
                return QuestionMetaData._childSerializers$_anonymous_$1();
            case 4:
                return LocationIntelligenceImpl.addressIdToGeofenceStateMap_delegate$lambda$0();
            case 5:
                return Long.valueOf(System.currentTimeMillis());
            case 6:
                return Drawable0_commonMainKt.meridian_check_circle_delegate$lambda$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
