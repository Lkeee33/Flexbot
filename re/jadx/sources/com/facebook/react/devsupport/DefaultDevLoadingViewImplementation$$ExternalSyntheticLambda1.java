package com.facebook.react.devsupport;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.models.AnnotationFrameLayout;
import com.amazon.rabbit.android.presentation.displayactionablecontent.DisplayActionableContentView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DefaultDevLoadingViewImplementation$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DefaultDevLoadingViewImplementation) obj).hideInternal();
                break;
            case 1:
                ((AnnotationFrameLayout) obj).requestFocus();
                break;
            default:
                DisplayActionableContentView.render$lambda$4$0$0$0((DisplayActionableContentView) obj, view);
                break;
        }
    }
}
