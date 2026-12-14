package com.amazon.rabbit.android.delivery.enterrecipientinfo;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.accesspoints.presentation.scancounterqrcode.ScanCounterQRCodeView;
import com.amazon.rabbit.android.lasthundredyards.presentation.gather.GatherPackagesView;
import com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions.MFAVerificationOptionsView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class EnterRecipientInfoView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ EnterRecipientInfoView$$ExternalSyntheticLambda1(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                EnterRecipientInfoView.render$lambda$2((EnterRecipientInfoView) viewGroup, view);
                break;
            case 1:
                ScanCounterQRCodeView.render$lambda$1((ScanCounterQRCodeView) viewGroup, view);
                break;
            case 2:
                GatherPackagesView._init_$lambda$2((GatherPackagesView) viewGroup, view);
                break;
            default:
                MFAVerificationOptionsView.setUpVerificationOptionsClickEventHandlers$lambda$0((MFAVerificationOptionsView) viewGroup, view);
                break;
        }
    }
}
