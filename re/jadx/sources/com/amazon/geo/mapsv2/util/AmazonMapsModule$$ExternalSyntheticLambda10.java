package com.amazon.geo.mapsv2.util;

import android.os.SystemClock;
import com.amazon.lastmile.itinerary.models.ForwardNodeType;
import com.amazon.lastmile.itinerary.models.OtherDeliveryInstructionsWorkflowConstruct;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel;
import com.amazon.rabbit.android.itinerary.brics.ItineraryMapRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.visualnav.internal.ui.views.SingleLaneGuidanceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AmazonMapsModule$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AmazonMapsModule$$ExternalSyntheticLambda10(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AmazonMapsModule.mapsSettingsManager_delegate$lambda$0();
            case 1:
                return ForwardNodeType._init_$_anonymous_();
            case 2:
                return OtherDeliveryInstructionsWorkflowConstruct._childSerializers$_anonymous_();
            case 3:
                return ContextualFeedbackViewModel.registerNavigationStrategies$lambda$0$5();
            case 4:
                return ItineraryMapRouter.handleAttachDetailDrawer$lambda$2();
            case 5:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 6:
                return Unit.INSTANCE;
            case 7:
                return Drawable0_commonMainKt.ic_dvcr_back_default_delegate$lambda$0();
            default:
                return SingleLaneGuidanceView.showLaneDirection$lambda$0();
        }
    }
}
