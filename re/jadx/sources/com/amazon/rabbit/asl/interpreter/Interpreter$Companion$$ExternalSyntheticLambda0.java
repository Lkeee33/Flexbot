package com.amazon.rabbit.asl.interpreter;

import com.amazon.lastmile.itinerary.models.ExtraHaulPickupWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.NotesWorkflowConstruct;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.jvm.functions.Function0;
import software.amazon.app.platform.renderer.InjectRendererComponentFinalRabbitAppComponent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class Interpreter$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Interpreter$Companion$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Interpreter.Companion.from$lambda$0();
            case 1:
                return ExtraHaulPickupWorkflowConstruct._childSerializers$_anonymous_$0();
            case 2:
                return NotesWorkflowConstruct._childSerializers$_anonymous_();
            case 3:
                return ContextualFeedbackViewModel.registerNavigationStrategies$lambda$0$3();
            case 4:
                return Drawable0_commonMainKt.ic_dvcr_passenger_side_three_wheeler_delegate$lambda$0();
            case 5:
                return String1_commonMainKt.take_photo_err_title_delegate$lambda$0();
            default:
                return InjectRendererComponentFinalRabbitAppComponent._get_iconResourceProvider_$lambda$0();
        }
    }
}
