package com.amazon.rabbit.android.presentation.pvd;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.checklist.ChecklistView;
import com.amazon.rabbit.android.onroad.presentation.scanpackages.ScanPackagesView;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions.CustomerReturnInstructionsView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class PVDPartialDeliveryDialog$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PVDPartialDeliveryDialog$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((PVDPartialDeliveryDialog) obj).onContinueDeliveryButtonClicked();
                break;
            case 1:
                ChecklistView._init_$lambda$1((ChecklistView) obj, view);
                break;
            case 2:
                ScanPackagesView._init_$lambda$0((ScanPackagesView) obj, view);
                break;
            case 3:
                DspAccountHomeFragment.onViewCreated$lambda$0((DspAccountHomeFragment) obj, view);
                break;
            default:
                CustomerReturnInstructionsView._init_$lambda$1((CustomerReturnInstructionsView) obj, view);
                break;
        }
    }
}
