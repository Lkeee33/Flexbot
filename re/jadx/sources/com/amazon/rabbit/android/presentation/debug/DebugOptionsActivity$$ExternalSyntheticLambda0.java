package com.amazon.rabbit.android.presentation.debug;

import android.view.View;
import com.amazon.rabbit.android.presentation.bottledeposit.collectdeposititem.CollectDepositItemView;
import com.amazon.rabbit.android.presentation.pvd.PinVerificationFailureFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DebugOptionsActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DebugOptionsActivity$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                CollectDepositItemView._init_$lambda$1((CollectDepositItemView) obj, view);
                break;
            default:
                ((PinVerificationFailureFragment) obj).onAcknowledgeButtonClick();
                break;
        }
    }
}
