package com.amazon.lastmile.itinerary.models;

import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class NodeType$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NodeType$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NodeType._init_$_anonymous_();
            case 1:
                return ExtraHaulPickupValidationDocumentWorkflowConstruct._childSerializers$_anonymous_$0();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return Drawable0_commonMainKt.ic_dvcr_passenger_side_stepvan_delegate$lambda$0();
            case 4:
                return String1_commonMainKt.take_photo_clicking_take_photo_button_delegate$lambda$0();
            case 5:
                return SynchronizedMessageBusQueueServiceManagerInternal.requestResponseOutboxProcessorChain$lambda$0$1();
            case 6:
                return NavigationViewV2.initGPSTrailManager$lambda$1$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
