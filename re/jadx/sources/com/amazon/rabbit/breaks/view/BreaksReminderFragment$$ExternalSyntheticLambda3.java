package com.amazon.rabbit.breaks.view;

import android.view.View;
import com.amazon.rabbit.activityhub.promotionsV3.details.PromotionV3DetailsView;
import com.amazon.rabbit.android.presentation.dialog.BluetoothNotificationDialog;
import com.amazon.rabbit.android.presentation.pickup.PackageListOverviewActivity;
import com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate;
import com.amazon.rabbit.doorstepservices.presentation.presentcustomerchoice.PresentExchangeCustomerChoiceConfirmationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class BreaksReminderFragment$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BreaksReminderFragment$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BreaksReminderFragment.onViewCreated$lambda$1((BreaksReminderFragment) obj, view);
                break;
            case 1:
                PromotionV3DetailsView.setHyperlink$lambda$0((PromotionV3DetailsView) obj, view);
                break;
            case 2:
                BluetoothNotificationDialog.onCreateView$lambda$0((BluetoothNotificationDialog) obj, view);
                break;
            case 3:
                PackageListOverviewActivity.setupBasicView$lambda$1((PackageOverviewViewUpdate) obj, view);
                break;
            default:
                PresentExchangeCustomerChoiceConfirmationView._init_$lambda$0((PresentExchangeCustomerChoiceConfirmationView) obj, view);
                break;
        }
    }
}
