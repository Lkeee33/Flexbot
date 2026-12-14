package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vsagrounding.VsaGroundingView;
import com.amazon.rabbit.android.presentation.checkin.partner.HelperCheckinReminderDialog;
import com.amazon.rabbit.android.presentation.home.dsp.SelectServiceAreaFragment;
import com.amazon.rabbit.android.shared.workflowblocker.FullscreenWorkflowBlockerView;
import com.amazon.rabbit.returns.business.returnissuepackageselection.ReturnIssuePackageSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursDialog$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursDialog$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BusinessHoursDialog) obj).dismiss();
                break;
            case 1:
                VsaGroundingView._init_$lambda$1((VsaGroundingView) obj, view);
                break;
            case 2:
                HelperCheckinReminderDialog.onViewCreated$lambda$5((HelperCheckinReminderDialog) obj, view);
                break;
            case 3:
                ((SelectServiceAreaFragment) obj).onServiceAreaNotListedButtonClicked();
                break;
            case 4:
                FullscreenWorkflowBlockerView._init_$lambda$1((FullscreenWorkflowBlockerView) obj, view);
                break;
            default:
                ReturnIssuePackageSelectionView._init_$lambda$1((ReturnIssuePackageSelectionView) obj, view);
                break;
        }
    }
}
