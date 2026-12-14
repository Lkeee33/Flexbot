package com.amazon.rabbit.android.auth.loginv2;

import android.view.View;
import com.amazon.rabbit.android.onroad.wasteservices.notification.WasteNotificationView;
import com.amazon.rabbit.pickup.commingle.routeprogress.RouteProgressView;
import com.scandit.datacapture.barcode.ar.ui.annotations.BarcodeArHeaderFooterElementDataHolder;
import com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info.u;
import com.withpersona.sdk2.inquiry.permissions.BottomSheetDialogView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class LoginView$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LoginView$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LoginView.setupGammaFlavorPicker$lambda$0((LoginView) obj, view);
                break;
            case 1:
                WasteNotificationView._init_$lambda$2((WasteNotificationView) obj, view);
                break;
            case 2:
                RouteProgressView.setUpActionButtonClick$lambda$0((RouteProgressView) obj, view);
                break;
            case 3:
                u.a((BarcodeArHeaderFooterElementDataHolder) obj, view);
                break;
            default:
                BottomSheetDialogView.showRendering$lambda$10$lambda$5((BottomSheetDialogView) obj, view);
                break;
        }
    }
}
