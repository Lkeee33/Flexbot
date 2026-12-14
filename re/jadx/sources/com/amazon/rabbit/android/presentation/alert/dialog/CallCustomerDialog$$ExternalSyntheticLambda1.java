package com.amazon.rabbit.android.presentation.alert.dialog;

import android.view.View;
import com.amazon.rabbit.android.motivation.presentation.dynamiccontent.DynamicContentView;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.EditSreconOverridesFragment;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.J0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class CallCustomerDialog$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CallCustomerDialog$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((CallCustomerDialog) obj).lambda$onCreateView$0(view);
                break;
            case 1:
                DynamicContentView.render$lambda$0((DynamicContentView) obj, view);
                break;
            case 2:
                EditSreconOverridesFragment.onCreateView$lambda$0$1((EditSreconOverridesFragment) obj, view);
                break;
            default:
                J0.a((J0) obj, view);
                break;
        }
    }
}
