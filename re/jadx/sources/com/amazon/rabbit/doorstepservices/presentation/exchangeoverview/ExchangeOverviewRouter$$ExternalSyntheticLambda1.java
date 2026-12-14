package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import android.view.View;
import com.amazon.flex.rabbit.sentinel.statemachine.states.blockedScreen.bric.BlockedScreenView;
import com.amazon.flex.rabbit.sentinel.statemachine.states.blockedScreen.bric.BlockedScreenViewState;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class ExchangeOverviewRouter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ExchangeOverviewRouter$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ExchangeOverviewRouter.showSkipStopsDialog$lambda$0$1$1((ExchangeOverviewRouter) this.f$0, (RDSModal) this.f$1, view);
                break;
            default:
                BlockedScreenView.render$lambda$0((BlockedScreenViewState) this.f$0, (BlockedScreenView) this.f$1, view);
                break;
        }
    }
}
