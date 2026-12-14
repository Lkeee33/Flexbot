package e;

import com.amazon.lastmile.itinerary.models.HandleWithCare;
import com.amazon.lastmile.itinerary.models.QuestionVerificationResult;
import com.amazon.lastmile.mobile.services.discovery.QueryRequest;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.ActualResourceCollectorsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda8(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3352w0.b();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return HandleWithCare._childSerializers$_anonymous_();
            case 3:
                return QuestionVerificationResult._childSerializers$_anonymous_();
            case 4:
                return QueryRequest._init_$_anonymous_();
            case 5:
                return LocationSystemStatusManager.recordMockStatusChangeEvent$lambda$0();
            case 6:
                return Drawable0_commonMainKt.ic_dvcr_back_van_delegate$lambda$0();
            default:
                return ActualResourceCollectorsKt.allDrawableResources_delegate$lambda$0();
        }
    }
}
