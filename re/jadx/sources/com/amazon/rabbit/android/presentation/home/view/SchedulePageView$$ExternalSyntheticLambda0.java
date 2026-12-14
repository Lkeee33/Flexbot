package com.amazon.rabbit.android.presentation.home.view;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.onroad.stops.grouping.EditGroupsDialogView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SchedulePageView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ SchedulePageView$$ExternalSyntheticLambda0(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                SchedulePageView.setLate$lambda$0((SchedulePageView) viewGroup, view);
                break;
            default:
                EditGroupsDialogView.render$lambda$2((EditGroupsDialogView) viewGroup, view);
                break;
        }
    }
}
