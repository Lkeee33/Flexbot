package com.amazon.rabbit.incidentreport.presentation;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.AddBriefDescriptionPresenter;
import com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.avdagreement.AvdAgreementDialog;
import com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.avdagreement.AvdAgreementRouter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class AddBriefDescriptionRenderer$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ AddBriefDescriptionRenderer$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                AddBriefDescriptionRenderer.renderModel$lambda$0$0((AddBriefDescriptionRenderer) this.f$0, (AddBriefDescriptionPresenter.Model) this.f$1, view);
                break;
            default:
                AvdAgreementRouter.onBind$lambda$0((AvdAgreementRouter) this.f$0, (AvdAgreementDialog) this.f$1, view);
                break;
        }
    }
}
