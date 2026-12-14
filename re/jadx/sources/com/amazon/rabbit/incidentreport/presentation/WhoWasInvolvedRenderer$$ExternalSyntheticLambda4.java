package com.amazon.rabbit.incidentreport.presentation;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.WhoWasInvolvedPresenter;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class WhoWasInvolvedRenderer$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ WhoWasInvolvedRenderer$$ExternalSyntheticLambda4(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                WhoWasInvolvedRenderer.renderModel$lambda$0((WhoWasInvolvedPresenter.Model) this.f$0, (WhoWasInvolvedRenderer) this.f$1, view);
                break;
            default:
                ((NavigationActivity) this.f$0).lambda$showEndBlockDialog$7((RDSModal) this.f$1, view);
                break;
        }
    }
}
