package com.amazon.rabbit.android.presentation.debug;

import android.view.View;
import com.amazon.rabbit.doorstepservices.presentation.enterpassword.EnterPasswordView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class EditTreatmentOverridesFragment$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ EditTreatmentOverridesFragment$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                EditTreatmentOverridesFragment.onCreateView$lambda$0$1((EditTreatmentOverridesFragment) obj, view);
                break;
            default:
                EnterPasswordView.lambda$0$0((EnterPasswordView) obj, view);
                break;
        }
    }
}
