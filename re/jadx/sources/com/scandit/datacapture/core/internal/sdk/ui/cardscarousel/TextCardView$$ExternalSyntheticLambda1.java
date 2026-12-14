package com.scandit.datacapture.core.internal.sdk.ui.cardscarousel;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class TextCardView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TextCardView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TextCardView.a((TextCardView) obj, view);
                break;
            default:
                PreviewMediaAnnotationDialog.setupAnnotationButtons$lambda$5((PreviewMediaAnnotationDialog) obj, view);
                break;
        }
    }
}
