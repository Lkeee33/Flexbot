package e;

import com.amazon.lastmile.itinerary.models.Item;
import com.amazon.lastmile.itinerary.models.QuestionVerificationResult;
import com.amazon.lastmile.mobile.services.discovery.QueryResponse;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.android.presentation.offers.OfferExperienceViewModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.ActualResourceCollectorsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class w0$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ w0$$ExternalSyntheticLambda9(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3352w0.c();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Item._childSerializers$_anonymous_();
            case 3:
                return QuestionVerificationResult._childSerializers$_anonymous_$0();
            case 4:
                return QueryResponse._childSerializers$_anonymous_();
            case 5:
                return LocationSystemStatusManager.startSystemStatusNotifications$lambda$0$0();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return OfferExperienceViewModel._showFilterActivity_delegate$lambda$0();
            case 8:
                return Drawable0_commonMainKt.ic_dvcr_cab_boxtruck_delegate$lambda$0();
            default:
                return ActualResourceCollectorsKt.allStringResources_delegate$lambda$0();
        }
    }
}
