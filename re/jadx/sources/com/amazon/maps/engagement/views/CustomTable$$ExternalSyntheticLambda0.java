package com.amazon.maps.engagement.views;

import android.view.View;
import com.amazon.flex.scheduling.unified.UnifiedSchedulingActivity;
import com.amazon.rabbit.activityhub.achievements.widget.AchievementsWidgetView;
import com.amazon.rabbit.android.onroad.presentation.unscan.UnscanPackagesView;
import com.amazon.rabbit.android.presentation.workschedule.view.ScheduledDayDetailView;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ExchangeConsolidatedSummaryView;
import com.amazon.rabbit.returns.business.later.ReturnLaterView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class CustomTable$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CustomTable$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                CustomTable.setupRowClickListeners$lambda$0((CustomTable.Item) obj, view);
                break;
            case 1:
                ((UnifiedSchedulingActivity) obj).onBackPressed();
                break;
            case 2:
                AchievementsWidgetView._init_$lambda$0((AchievementsWidgetView) obj, view);
                break;
            case 3:
                UnscanPackagesView._init_$lambda$2((UnscanPackagesView) obj, view);
                break;
            case 4:
                ((ScheduledDayDetailView) obj).lambda$setupBindings$1(view);
                break;
            case 5:
                ExchangeConsolidatedSummaryView.setupClickListeners$lambda$0((ExchangeConsolidatedSummaryView) obj, view);
                break;
            default:
                ReturnLaterView.continueListener$lambda$0((ReturnLaterView) obj, view);
                break;
        }
    }
}
