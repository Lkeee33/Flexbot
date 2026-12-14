package com.amazon.rabbit.android.onroad.stops.grouping;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.presentation.home.view.PendingReturnPageView;
import com.amazon.rabbit.avd.presentation.enterrecipientinformation.EnterRecipientInformationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class EditGroupsDialogView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ EditGroupsDialogView$$ExternalSyntheticLambda1(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                EditGroupsDialogView.render$lambda$1((EditGroupsDialogView) viewGroup, view);
                break;
            case 1:
                PendingReturnPageView.initialize$lambda$0((PendingReturnPageView) viewGroup, view);
                break;
            default:
                EnterRecipientInformationView.initDateInput$lambda$0$0((EnterRecipientInformationView) viewGroup, view);
                break;
        }
    }
}
