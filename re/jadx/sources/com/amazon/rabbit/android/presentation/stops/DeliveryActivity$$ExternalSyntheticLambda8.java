package com.amazon.rabbit.android.presentation.stops;

import android.view.View;
import com.amazon.flex.scheduling.reservations.transfers.TransferReservationView;
import com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DeliveryActivity$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeliveryActivity$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DeliveryActivity) obj).lambda$onCreate$4(view);
                break;
            case 1:
                TransferReservationView.initViews$lambda$1((TransferReservationView) obj, view);
                break;
            case 2:
                AddBusinessHoursView._init_$lambda$2((AddBusinessHoursView) obj, view);
                break;
            case 3:
                ((RabbitDrawerManager) obj).onCallDriverSupport();
                break;
            default:
                ((NavigationActivity) obj).lambda$initializeViewsAndListeners$6(view);
                break;
        }
    }
}
