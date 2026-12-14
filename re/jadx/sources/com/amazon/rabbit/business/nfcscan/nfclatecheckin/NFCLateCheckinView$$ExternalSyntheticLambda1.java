package com.amazon.rabbit.business.nfcscan.nfclatecheckin;

import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.android.accesspoints.presentation.scancoreblelockerspackage.ScanCoreBlePackageView;
import com.amazon.rabbit.android.delivery.enterrecipientinfo.EnterRecipientInfoView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class NFCLateCheckinView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ NFCLateCheckinView$$ExternalSyntheticLambda1(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                NFCLateCheckinView._init_$lambda$1((NFCLateCheckinView) viewGroup, view);
                break;
            case 1:
                ScanCoreBlePackageView._init_$lambda$0((ScanCoreBlePackageView) viewGroup, view);
                break;
            default:
                EnterRecipientInfoView.render$lambda$1((EnterRecipientInfoView) viewGroup, view);
                break;
        }
    }
}
