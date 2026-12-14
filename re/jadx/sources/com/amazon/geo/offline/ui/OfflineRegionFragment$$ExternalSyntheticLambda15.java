package com.amazon.geo.offline.ui;

import android.view.View;
import com.amazon.driversafety.enforcement.disclaimer.DisclaimerFragment;
import com.amazon.rabbit.android.dvic.presentation.vsagrounding.VsaGroundingView;
import com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan.ManualHelperCodeInputView;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientsFragment;
import com.amazon.rabbit.android.presentation.home.dsp.WaitForWorkFragment;
import com.amazon.rabbit.avd.presentation.displayactionablecontent.DisplayActionableContentView;
import com.amazon.rabbit.returns.business.returnissueselection.ReturnIssueSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class OfflineRegionFragment$$ExternalSyntheticLambda15 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OfflineRegionFragment$$ExternalSyntheticLambda15(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((OfflineRegionFragment) obj).fetchOfflineRegions();
                break;
            case 1:
                DisclaimerFragment.onViewCreated$lambda$0((DisclaimerFragment) obj, view);
                break;
            case 2:
                VsaGroundingView._init_$lambda$5((VsaGroundingView) obj, view);
                break;
            case 3:
                ManualHelperCodeInputView._init_$lambda$1((ManualHelperCodeInputView) obj, view);
                break;
            case 4:
                ((DeliveryRecipientsFragment) obj).lambda$onCreateView$0(view);
                break;
            case 5:
                ((WaitForWorkFragment) obj).lambda$onCreateView$0(view);
                break;
            case 6:
                DisplayActionableContentView.render$lambda$3$0$0$0((DisplayActionableContentView) obj, view);
                break;
            default:
                ReturnIssueSelectionView._init_$lambda$0((ReturnIssueSelectionView) obj, view);
                break;
        }
    }
}
