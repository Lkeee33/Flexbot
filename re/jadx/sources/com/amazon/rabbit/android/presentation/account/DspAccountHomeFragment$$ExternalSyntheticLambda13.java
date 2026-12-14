package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.loadingscreen.LoadingScreenView;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentView;
import com.amazon.rabbit.android.presentation.handlewithcare.HandleWithCareInfoDialog;
import com.amazon.rabbit.android.presentation.presentinstructions.PresentInstructionsView;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.widgetfeed.RouteItemViewHolder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda13(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DspAccountHomeFragment.setupBindings$lambda$2((DspAccountHomeFragment) obj, view);
                break;
            case 1:
                LoadingScreenView.render$lambda$0((LoadingScreenView) obj, view);
                break;
            case 2:
                LicensePlateEnrollmentView.setNavigationBackArrow$lambda$0((LicensePlateEnrollmentView) obj, view);
                break;
            case 3:
                ((HandleWithCareInfoDialog) obj).dismiss();
                break;
            case 4:
                PresentInstructionsView.render$lambda$2$0((PresentInstructionsView) obj, view);
                break;
            default:
                RouteItemViewHolder.setupExpandCollapse$lambda$0((RouteItemViewHolder) obj, view);
                break;
        }
    }
}
