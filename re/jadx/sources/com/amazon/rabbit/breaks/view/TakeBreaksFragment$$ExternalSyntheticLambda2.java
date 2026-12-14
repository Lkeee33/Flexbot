package com.amazon.rabbit.breaks.view;

import android.view.View;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlockfailure.LockboxUnlockFailureView;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class TakeBreaksFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TakeBreaksFragment$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TakeBreaksFragment.onActivityCreated$lambda$4((TakeBreaksFragment) obj, view);
                break;
            case 1:
                ((RDSModal) obj).dismiss();
                break;
            case 2:
                LockboxUnlockFailureView.lambda$0$1((LockboxUnlockFailureView) obj, view);
                break;
            default:
                LegacyCashCollectionFragment.onCreateView$lambda$2$0((LegacyCashCollectionFragment) obj, view);
                break;
        }
    }
}
