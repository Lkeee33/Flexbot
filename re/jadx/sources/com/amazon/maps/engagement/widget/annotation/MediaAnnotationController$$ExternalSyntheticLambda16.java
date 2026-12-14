package com.amazon.maps.engagement.widget.annotation;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.confirmmedia.ConfirmPhotoView;
import com.amazon.rabbit.android.routepause.presentation.fullscreenmodal.FullScreenModalView;
import com.amazon.rds.modal.RDSModal;
import com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView;
import com.withpersona.sdk2.inquiry.selfie.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda12;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaAnnotationController$$ExternalSyntheticLambda16 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaAnnotationController$$ExternalSyntheticLambda16(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MediaAnnotationController) obj).undoLastEdit();
                break;
            case 1:
                ConfirmPhotoView._init_$lambda$1((ConfirmPhotoView) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            case 3:
                FullScreenModalView.render$lambda$2$0$0$0((FullScreenModalView) obj, view);
                break;
            case 4:
                CardsCarouselView.b((CardsCarouselView) obj, view);
                break;
            default:
                ((CameraScreenRunner$$ExternalSyntheticLambda12) obj).invoke();
                break;
        }
    }
}
