package com.amazon.flex.rabbit.sentinel.takeSelfie;

import android.view.View;
import com.amazon.rabbit.android.keyforbusiness.lockbox.keyreturn.LockboxKeyReturnView;
import com.amazon.rabbit.pickup.routescaninstructions.RouteScanInstructionsView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class TakeSelfieView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TakeSelfieView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TakeSelfieView._init_$lambda$1((TakeSelfieView) obj, view);
                break;
            case 1:
                LockboxKeyReturnView.lambda$0$1((LockboxKeyReturnView) obj, view);
                break;
            case 2:
                ((Function0) obj).invoke();
                break;
            default:
                RouteScanInstructionsView._init_$lambda$1((RouteScanInstructionsView) obj, view);
                break;
        }
    }
}
