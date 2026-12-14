package com.amazon.rabbit.android.presentation.scan;

import android.view.View;
import com.amazon.rabbit.android.onroad.core.contactcustomer.ContactCustomerView;
import com.amazon.rabbit.android.presentation.alert.dialog.UpdatePhoneNumberDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class CubeOutScanFragment$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CubeOutScanFragment$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                CubeOutScanFragment.initViewData$lambda$1((CubeOutScanFragment) obj, view);
                break;
            case 1:
                ContactCustomerView._init_$lambda$1((ContactCustomerView) obj, view);
                break;
            default:
                ((UpdatePhoneNumberDialog) obj).lambda$onCreateView$0(view);
                break;
        }
    }
}
