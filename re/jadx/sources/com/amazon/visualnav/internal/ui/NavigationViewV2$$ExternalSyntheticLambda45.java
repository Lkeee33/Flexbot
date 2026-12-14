package com.amazon.visualnav.internal.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.stops.lockers.LockersQRCodeActivity;
import com.scandit.datacapture.barcode.internal.module.count.ui.toolbar.BarcodeCountToolbarView;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.C3056h;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda45 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda45(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewV2.initListeners$lambda$2((NavigationViewV2) obj, view);
                break;
            case 1:
                ((LockersQRCodeActivity) obj).lambda$onCreate$1(view);
                break;
            case 2:
                BarcodeCountToolbarView.a((BarcodeCountToolbarView) obj, view);
                break;
            default:
                C3056h.a((C3056h) obj, view);
                break;
        }
    }
}
