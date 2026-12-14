package com.amazon.rabbit.doorstepservices.presentation.view;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import com.amazon.rabbit.activityhub.rewards.levelDetails.bric.view.RewardsLevelDetailsView;
import com.amazon.rabbit.activityhub.rewards.levelDetails.gateway.TextDefinition;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaView;
import com.amazon.rabbit.android.presentation.settings.PhoneNumberVerificationActivity;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class ZoomableImageView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ZoomableImageView$$ExternalSyntheticLambda0(int i2, KeyEvent.Callback callback, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = callback;
        this.f$1 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ZoomableImageView.setAttributes$lambda$2((ZoomableImageView) this.f$0, (Context) this.f$1, view);
                break;
            case 1:
                RewardsLevelDetailsView.renderDetailRows$lambda$0$0((RewardsLevelDetailsView) this.f$0, (TextDefinition) this.f$1, view);
                break;
            case 2:
                PreviewMediaView.lambda$0$0((ImageView) this.f$0, (PreviewMediaView) this.f$1, view);
                break;
            default:
                ((PhoneNumberVerificationActivity) this.f$0).lambda$showUnableToVerifyDialog$3((RDSModal) this.f$1, view);
                break;
        }
    }
}
