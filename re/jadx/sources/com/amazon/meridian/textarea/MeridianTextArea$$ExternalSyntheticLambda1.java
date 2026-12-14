package com.amazon.meridian.textarea;

import android.view.KeyEvent;
import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaView;
import com.amazon.rabbit.android.presentation.dialog.carousel.ViewCarouselDialog;
import com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianTextArea$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ MeridianTextArea$$ExternalSyntheticLambda1(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                super/*android.view.View*/.performClick();
                break;
            case 1:
                PreviewMediaView.showEditButton$lambda$0$0((PreviewMediaView) callback, view);
                break;
            case 2:
                ViewCarouselDialog.lambda$0$1((ViewCarouselDialog) callback, view);
                break;
            default:
                ValidateManualCodeEntryView.setAssets$lambda$6((ValidateManualCodeEntryView) callback, view);
                break;
        }
    }
}
