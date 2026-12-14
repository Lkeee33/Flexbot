package com.amazon.rabbit.android.scanner.bric.scanqrcode;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingActivity;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaDialog;
import com.amazon.rabbit.android.presentation.instantoffers.InstantOffersDetailActivity;
import com.amazon.rabbit.android.presentation.settings.PhoneNumberInputFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class ScanQRCodeView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScanQRCodeView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ScanQRCodeView.render$lambda$1((ScanQRCodeView) obj, view);
                break;
            case 1:
                PreferredSchedulingActivity.onCreate$lambda$2$0((PreferredSchedulingActivity) obj, view);
                break;
            case 2:
                ((PreviewMediaDialog) obj).dismiss();
                break;
            case 3:
                ((InstantOffersDetailActivity) obj).lambda$setupBindings$0(view);
                break;
            default:
                ((PhoneNumberInputFragment) obj).lambda$onCreateView$0(view);
                break;
        }
    }
}
