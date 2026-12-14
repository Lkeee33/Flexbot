package com.amazon.meridian.modal;

import android.view.View;
import com.amazon.rabbit.android.keyforbusiness.lockbox.storeavailability.LockboxStoreAvailabilityView;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.amazon.rabbit.android.presentation.legal.LegalFragment;
import com.amazon.rabbit.android.stopdetail.header.PresentStopDetailHeaderView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianModal$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianModal$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MeridianModal) obj).dismiss();
                break;
            case 1:
                LockboxStoreAvailabilityView._init_$lambda$1((LockboxStoreAvailabilityView) obj, view);
                break;
            case 2:
                LegacyCashCollectionFragment.onViewCreated$lambda$3((LegacyCashCollectionFragment) obj, view);
                break;
            case 3:
                LegalFragment.onCreateView$lambda$0$1((LegalFragment) obj, view);
                break;
            default:
                PresentStopDetailHeaderView._init_$lambda$1((PresentStopDetailHeaderView) obj, view);
                break;
        }
    }
}
