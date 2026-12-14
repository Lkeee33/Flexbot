package com.amazon.rabbit.android.presentation.settings;

import android.view.View;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OtpCodeVerifyFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ RDSModal f$0;

    public /* synthetic */ OtpCodeVerifyFragment$$ExternalSyntheticLambda2(RDSModal rDSModal, int i2) {
        this.$r8$classId = i2;
        this.f$0 = rDSModal;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        RDSModal rDSModal = this.f$0;
        switch (i2) {
            case 0:
                rDSModal.dismiss();
                break;
            default:
                rDSModal.dismiss();
                break;
        }
    }
}
