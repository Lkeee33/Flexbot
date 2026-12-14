package com.amazon.rabbit.android.presentation.arrivalscan;

import android.view.View;
import com.amazon.flex.scheduling.vegas.presentation.views.card.ViewActionDelegate;
import com.amazon.flex.scheduling.vegas.presentation.views.card.rows.IONavigationRowView;
import com.amazon.flex.scheduling.vegas.presentation.views.model.NavigationDestination;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class PickupRouteOverviewActivity$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ PickupRouteOverviewActivity$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                PickupRouteOverviewActivity.onCreate$lambda$1((PickupRouteOverviewActivity) this.f$0, (String) this.f$1, view);
                break;
            default:
                IONavigationRowView.initViews$lambda$2((ViewActionDelegate) this.f$0, (NavigationDestination) this.f$1, view);
                break;
        }
    }
}
