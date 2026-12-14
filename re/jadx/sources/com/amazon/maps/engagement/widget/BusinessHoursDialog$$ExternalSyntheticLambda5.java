package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.driversafety.enforcement.atstopsummary.AtStopSummaryView;
import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessView;
import com.amazon.rabbit.android.dvic.presentation.vsagrounding.VsaGroundingView;
import com.amazon.rabbit.android.presentation.checkin.partner.driver.helpercheckin.HelperCheckinView;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2.ExchangeConsolidatedSummaryPhase2View;
import com.amazon.rabbit.returns.business.returnissuepackageselection.ReturnIssuePackageSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursDialog$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BusinessHoursDialog) obj).saveChanges();
                break;
            case 1:
                AtStopSummaryView._init_$lambda$0((AtStopSummaryView) obj, view);
                break;
            case 2:
                FloorAccessView.setGrantFloorAccessButton$lambda$0((FloorAccessView) obj, view);
                break;
            case 3:
                VsaGroundingView._init_$lambda$2((VsaGroundingView) obj, view);
                break;
            case 4:
                HelperCheckinView._init_$lambda$1((HelperCheckinView) obj, view);
                break;
            case 5:
                ExchangeConsolidatedSummaryPhase2View.setupClickListeners$lambda$0((ExchangeConsolidatedSummaryPhase2View) obj, view);
                break;
            default:
                ReturnIssuePackageSelectionView.lambda$2$0((ReturnIssuePackageSelectionView) obj, view);
                break;
        }
    }
}
