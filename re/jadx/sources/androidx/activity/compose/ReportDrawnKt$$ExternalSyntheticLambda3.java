package androidx.activity.compose;

import com.amazon.lastmile.itinerary.models.ExtraHaulPickupWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.Note;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ReportDrawnKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ReportDrawnKt$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(ReportDrawnKt.ReportDrawn$lambda$0$0());
            case 1:
                return ExtraHaulPickupWorkflowConstruct._childSerializers$_anonymous_();
            case 2:
                return Note._childSerializers$_anonymous_();
            case 3:
                return ContextualFeedbackViewModel.registerNavigationStrategies$lambda$0$2();
            case 4:
                return Unit.INSTANCE;
            case 5:
                return Drawable0_commonMainKt.ic_dvcr_cab_three_wheeler_delegate$lambda$0();
            default:
                return String1_commonMainKt.take_photo_clicking_use_photo_button_delegate$lambda$0();
        }
    }
}
