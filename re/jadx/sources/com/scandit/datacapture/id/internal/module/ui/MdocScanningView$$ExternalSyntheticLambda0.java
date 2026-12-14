package com.scandit.datacapture.id.internal.module.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.alcohol.VerifiedDeliveryFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class MdocScanningView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MdocScanningView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MdocScanningView.updateRequestingBluetoothView$lambda$0((MdocScanningView) obj, view);
                break;
            default:
                ((VerifiedDeliveryFragment) obj).lambda$onViewCreated$0(view);
                break;
        }
    }
}
