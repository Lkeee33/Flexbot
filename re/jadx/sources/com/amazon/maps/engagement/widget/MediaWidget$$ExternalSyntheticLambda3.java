package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto.ConfirmPhotoView;
import com.amazon.rabbit.pickup.declineroutemodal.DeclineRouteModalView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaWidget$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaWidget$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MediaWidget.setupButtons$lambda$1((MediaWidget) obj, view);
                break;
            case 1:
                ((RDSModal) obj).dismiss();
                break;
            case 2:
                ConfirmPhotoView._init_$lambda$1((ConfirmPhotoView) obj, view);
                break;
            default:
                DeclineRouteModalView.primaryButtonClick$lambda$0((DeclineRouteModalView) obj, view);
                break;
        }
    }
}
