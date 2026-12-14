package com.amazon.rds.alert;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.reactnative.PioneerCodegenRemoteActivity;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersVideoActivity;
import com.amazon.rabbit.android.presentation.widget.EditTextRadioListItemView;
import com.amazon.rds.modal.RDSModal;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.r;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RDSAlert$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSAlert$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RDSAlert.updateClose$lambda$0((RDSAlert) obj, view);
                break;
            case 1:
                NewSummaryView._init_$lambda$0((NewSummaryView) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            case 3:
                DspAccountHomeFragment.onCreateView$lambda$0$0((DspAccountHomeFragment) obj, view);
                break;
            case 4:
                ((PioneerCodegenRemoteActivity) obj).showHelpOptions();
                break;
            case 5:
                ((LockersVideoActivity) obj).lambda$showBleAsPrimary$3(view);
                break;
            case 6:
                EditTextRadioListItemView.setupView$lambda$1((EditTextRadioListItemView) obj, view);
                break;
            case 7:
                NavigationViewV2.initListeners$lambda$5((NavigationViewV2) obj, view);
                break;
            default:
                r.a((r) obj, view);
                break;
        }
    }
}
