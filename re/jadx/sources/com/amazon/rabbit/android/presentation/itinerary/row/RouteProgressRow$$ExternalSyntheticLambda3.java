package com.amazon.rabbit.android.presentation.itinerary.row;

import android.content.res.Resources;
import android.view.View;
import com.amazon.rabbit.doorstepservices.presentation.exchangeoverview.ExchangeOverviewRouter;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RouteProgressRow$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RouteProgressRow$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RouteProgressRow.setupInfoIconClickListener$lambda$0((RouteProgressRow) this.f$0, (Resources) this.f$1, view);
                break;
            default:
                ExchangeOverviewRouter.showSkipStopsDialog$lambda$0$1$0((ExchangeOverviewRouter) this.f$0, (RDSModal) this.f$1, view);
                break;
        }
    }
}
