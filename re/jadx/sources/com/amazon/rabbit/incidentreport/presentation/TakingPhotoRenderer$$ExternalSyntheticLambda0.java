package com.amazon.rabbit.incidentreport.presentation;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.TakingPhotoPresenter;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView$$ExternalSyntheticLambda8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class TakingPhotoRenderer$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ TakingPhotoRenderer$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                TakingPhotoRenderer.renderModel$lambda$0((TakingPhotoRenderer) this.f$0, (TakingPhotoPresenter.Model) this.f$1, view);
                break;
            default:
                AddBusinessHoursView.setTimePicker$lambda$3((AddBusinessHoursView) this.f$0, (AddBusinessHoursView$$ExternalSyntheticLambda8) this.f$1, view);
                break;
        }
    }
}
