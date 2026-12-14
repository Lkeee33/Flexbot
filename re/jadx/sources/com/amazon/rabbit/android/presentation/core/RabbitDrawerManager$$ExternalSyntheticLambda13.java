package com.amazon.rabbit.android.presentation.core;

import android.content.Intent;
import android.view.View;
import com.amazon.rabbit.android.delivery.selectdeliveryreason.SelectDeliveryReasonView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda13(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RabbitDrawerManager.maybeAddAppplatformDemo$lambda$0((RabbitDrawerManager) this.f$0, (Intent) this.f$1, view);
                break;
            default:
                SelectDeliveryReasonView.handleCommand$lambda$1$0$0((RDSModal) this.f$0, (SelectDeliveryReasonView) this.f$1, view);
                break;
        }
    }
}
