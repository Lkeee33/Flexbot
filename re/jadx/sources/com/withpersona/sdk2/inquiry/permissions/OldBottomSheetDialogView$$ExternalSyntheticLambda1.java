package com.withpersona.sdk2.inquiry.permissions;

import android.view.View;
import com.amazon.driversafety.rabbit.enforcement.disclaimer.SpeedLimitDisclaimerFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class OldBottomSheetDialogView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OldBottomSheetDialogView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                OldBottomSheetDialogView.showRendering$lambda$12$lambda$7((OldBottomSheetDialogView) obj, view);
                break;
            default:
                SpeedLimitDisclaimerFragment.onViewCreated$lambda$0((SpeedLimitDisclaimerFragment) obj, view);
                break;
        }
    }
}
