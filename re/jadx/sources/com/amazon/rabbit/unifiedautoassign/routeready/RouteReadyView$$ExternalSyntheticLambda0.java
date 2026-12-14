package com.amazon.rabbit.unifiedautoassign.routeready;

import android.view.View;
import com.amazon.flex.scheduling.instantoffers.ui.reach.InstantOfferReachBinder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RouteReadyView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RouteReadyView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RouteReadyView.primaryButtonClick$lambda$0((RouteReadyView) obj, view);
                break;
            default:
                InstantOfferReachBinder.bind$lambda$0((InstantOfferReachBinder) obj, view);
                break;
        }
    }
}
