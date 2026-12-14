package com.amazon.rabbit.android.shared.view;

import android.view.View;
import com.amazon.flex.scheduling.ui.viewutils.RateLimitUnitWrapper;
import com.amazon.rabbit.android.communication.brics.chat.ChatView;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.TakePhotoView;
import com.amazon.rabbit.android.presentation.delivery.CameraViewFragment;
import com.amazon.rabbit.avd.presentation.challengerecipientage.ChallengeRecipientAgeView;
import com.amazon.rabbit.returns.business.packagedamaged.PackageDamagedView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class VideoViewLayout$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ VideoViewLayout$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                VideoViewLayout.setVideo$lambda$0$1((VideoViewLayout) obj, view);
                break;
            case 1:
                RateLimitUnitWrapper.activate$default((RateLimitUnitWrapper) obj, null, 1, null);
                break;
            case 2:
                ChatView.setup$lambda$0((ChatView) obj, view);
                break;
            case 3:
                TakePhotoView._init_$lambda$4((TakePhotoView) obj, view);
                break;
            case 4:
                ((CameraViewFragment) obj).toggleLight();
                break;
            case 5:
                ChallengeRecipientAgeView.lambda$2$0((ChallengeRecipientAgeView) obj, view);
                break;
            default:
                PackageDamagedView.render$lambda$1((PackageDamagedView) obj, view);
                break;
        }
    }
}
