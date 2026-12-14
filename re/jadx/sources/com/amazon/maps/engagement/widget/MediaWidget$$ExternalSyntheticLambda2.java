package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.auth.loginv2.LoginView;
import com.amazon.rabbit.android.communication.brics.conversationcoordinator.ConversationCoordinatorView;
import com.amazon.rabbit.android.presentation.delivery.PinInputFragment;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto.ConfirmPhotoView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaWidget$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaWidget$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MediaWidget.setupButtons$lambda$0((MediaWidget) obj, view);
                break;
            case 1:
                LoginView.setupButtonListeners$lambda$1((LoginView) obj, view);
                break;
            case 2:
                ConversationCoordinatorView.getActionItems$lambda$1((ConversationCoordinatorView) obj, view);
                break;
            case 3:
                ((PinInputFragment) obj).onSubmitButtonClick();
                break;
            default:
                ConfirmPhotoView._init_$lambda$0((ConfirmPhotoView) obj, view);
                break;
        }
    }
}
