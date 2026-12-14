package com.amazon.visualnav.internal.ui.camera;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.amazon.flex.scheduling.network.service.calls.AcceptReplacementOfferServiceCall;
import com.amazon.flex.scheduling.offers.common.model.AcceptReplacementOfferResult;
import com.amazon.flex.scheduling.offers.replacement.ui.ReplacementOfferScreenKt;
import com.amazon.flex.scheduling.offers.utils.OneTimeEvent;
import com.amazon.nav.navigation.PositionUpdate;
import com.amazon.rabbit.android.presentation.offers.OffersExperienceCardsUXActivity;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationCameraV2$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationCameraV2$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return NavigationCameraV2.subscribe$lambda$0$2((NavigationCameraV2) obj2, (PositionUpdate) obj);
            case 1:
                return AcceptReplacementOfferServiceCall.execute$lambda$0$0((Ref$ObjectRef) obj2, (AcceptReplacementOfferResult) obj);
            case 2:
                return ReplacementOfferScreenKt.RdsPillBadge$lambda$0$0((String) obj2, (SemanticsPropertyReceiver) obj);
            case 3:
                return OffersExperienceCardsUXActivity.setupObservers$lambda$0((OffersExperienceCardsUXActivity) obj2, (OneTimeEvent) obj);
            default:
                return StopExecutionWorkflowV6Enhanced.SetPrepareToInProgressFilterInput.after$lambda$0(obj2, obj);
        }
    }
}
