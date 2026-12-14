package com.amazon.rabbit.android.presentation.legal;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.container.FeedbackContainerView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlockfailure.LockboxUnlockFailureView;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.amazon.rabbit.android.presentation.scan.ScanlessDeliveryReviewFragment;
import com.amazon.rabbit.geofencemonitor.StationGeofenceExitModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class LegalFragment$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LegalFragment$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LegalFragment.privacyNoticeEnabled$lambda$0((LegalFragment) obj, view);
                break;
            case 1:
                FeedbackContainerView._init_$lambda$1((FeedbackContainerView) obj, view);
                break;
            case 2:
                LockboxUnlockFailureView.lambda$0$0((LockboxUnlockFailureView) obj, view);
                break;
            case 3:
                LegacyCashCollectionFragment.onCreateView$lambda$1$0((LegacyCashCollectionFragment) obj, view);
                break;
            case 4:
                ((ScanlessDeliveryReviewFragment) obj).lambda$onCreateView$0(view);
                break;
            default:
                ((StationGeofenceExitModal) obj).dismiss();
                break;
        }
    }
}
