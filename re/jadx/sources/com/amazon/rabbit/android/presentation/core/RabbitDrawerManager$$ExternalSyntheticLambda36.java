package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import android.widget.TextView;
import com.amazon.flex.scheduling.data.offer.model.SchedulingUIExtension;
import com.amazon.flex.scheduling.offers.offerdetails.presentation.OfferDetailsHeaderView;
import com.amazon.rabbit.android.onroad.presentation.businesshours.BusinessHoursRowView;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda36 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda36(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RabbitDrawerManager.setupProfiler$lambda$0$0((RabbitDrawerManager) this.f$0, (TextView) this.f$1, view);
                break;
            case 1:
                OfferDetailsHeaderView.setupToolbar$lambda$3$0((OfferDetailsHeaderView) this.f$0, (SchedulingUIExtension.HeaderModification.ToolbarButton) this.f$1, view);
                break;
            default:
                AddBusinessHoursView.setDayOverviewRows$lambda$0$0((AddBusinessHoursView) this.f$0, (BusinessHoursRowView) this.f$1, view);
                break;
        }
    }
}
