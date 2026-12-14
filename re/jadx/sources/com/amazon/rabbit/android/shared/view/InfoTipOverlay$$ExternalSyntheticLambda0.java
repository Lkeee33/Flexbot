package com.amazon.rabbit.android.shared.view;

import android.view.View;
import com.amazon.flex.scheduling.offers.presentation.footerbuttonsview.DoubleButtonsFooterView;
import com.amazon.rabbit.android.presentation.debug.EditTreatmentOverridesFragment;
import com.amazon.rabbit.doorstepservices.presentation.enterpassword.EnterPasswordView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class InfoTipOverlay$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InfoTipOverlay$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                InfoTipOverlay.onAttachedToWindow$lambda$0((InfoTipOverlay) obj, view);
                break;
            case 1:
                DoubleButtonsFooterView.setPrimaryButtonOnClickListener$lambda$1((DoubleButtonsFooterView) obj, view);
                break;
            case 2:
                EditTreatmentOverridesFragment.onCreateView$lambda$0$2((EditTreatmentOverridesFragment) obj, view);
                break;
            default:
                EnterPasswordView._init_$lambda$2((EnterPasswordView) obj, view);
                break;
        }
    }
}
