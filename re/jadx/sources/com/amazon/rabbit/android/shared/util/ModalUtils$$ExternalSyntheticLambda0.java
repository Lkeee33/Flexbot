package com.amazon.rabbit.android.shared.util;

import android.view.View;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersVideoActivity;
import com.amazon.rabbit.android.presentation.widget.PhoneSettingsSwitchDialog;
import com.amazon.rabbit.returns.business.actionablesummary.ActionableSummaryView;
import com.amazon.rds.modal.RDSModal;
import com.amazon.visualnav.internal.ui.NavigationViewV2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class ModalUtils$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ModalUtils$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RDSModal) obj).dismiss();
                break;
            case 1:
                ((LockersVideoActivity) obj).lambda$onCompletion$4(view);
                break;
            case 2:
                ((PhoneSettingsSwitchDialog) obj).onPrimaryButtonClick(view);
                break;
            case 3:
                ActionableSummaryView.returnCallback$lambda$0((ActionableSummaryView) obj, view);
                break;
            default:
                ((NavigationViewV2) obj).onRouteOverviewClicked();
                break;
        }
    }
}
