package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.N;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda19 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda19(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DspAccountHomeFragment.setupOfflineModeToggle$lambda$1((DspAccountHomeFragment) obj, view);
                break;
            default:
                N.c((N) obj, view);
                break;
        }
    }
}
