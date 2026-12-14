package com.amazon.visualnav.internal.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersQRCodeActivity;
import com.scandit.datacapture.barcode.internal.module.count.ui.toolbar.BarcodeCountToolbarView;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.C3062o;
import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpBottomSheetController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda46 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda46(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewV2.initListeners$lambda$3((NavigationViewV2) obj, view);
                break;
            case 1:
                DspAccountHomeFragment.onViewCreated$lambda$5((DspAccountHomeFragment) obj, view);
                break;
            case 2:
                ((LockersQRCodeActivity) obj).lambda$onCreate$2(view);
                break;
            case 3:
                BarcodeCountToolbarView.b((BarcodeCountToolbarView) obj, view);
                break;
            case 4:
                C3062o.a((C3062o) obj, view);
                break;
            default:
                HelpBottomSheetController.close$default((HelpBottomSheetController) obj, null, 1, null);
                break;
        }
    }
}
