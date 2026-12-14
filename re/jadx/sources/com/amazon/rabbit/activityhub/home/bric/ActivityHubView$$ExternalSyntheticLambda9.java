package com.amazon.rabbit.activityhub.home.bric;

import android.app.AlertDialog;
import android.view.KeyEvent;
import android.view.View;
import com.amazon.rabbit.android.presentation.delivery.deliverybox.EnterDeliveryBoxInfoView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ActivityHubView$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ KeyEvent.Callback f$1;

    public /* synthetic */ ActivityHubView$$ExternalSyntheticLambda9(int i2, KeyEvent.Callback callback, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ActivityHubView.showNewVisitToStandingsV2Modal$lambda$0((ActivityHubView) this.f$0, (AlertDialog) this.f$1, view);
                break;
            default:
                EnterDeliveryBoxInfoView.showSkipStepModal$lambda$1$0$0((RDSModal) this.f$0, (EnterDeliveryBoxInfoView) this.f$1, view);
                break;
        }
    }
}
