package com.amazon.rabbit.android.communication.brics.chat;

import android.view.View;
import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessView;
import com.amazon.rabbit.android.presentation.delivery.CameraViewFragment;
import com.amazon.rabbit.avd.presentation.challengerecipientage.ChallengeRecipientAgeView;
import com.amazon.rabbit.returns.business.packagedamaged.PackageDamagedView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ChatView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ChatView$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ChatView.setup$lambda$1((ChatView) obj, view);
                break;
            case 1:
                FloorAccessView.setStartInput$lambda$0((FloorAccessView) obj, view);
                break;
            case 2:
                CameraViewFragment.onCreateView$lambda$0$1((CameraViewFragment) obj, view);
                break;
            case 3:
                ChallengeRecipientAgeView.lambda$2$1((ChallengeRecipientAgeView) obj, view);
                break;
            default:
                PackageDamagedView.render$lambda$2((PackageDamagedView) obj, view);
                break;
        }
    }
}
