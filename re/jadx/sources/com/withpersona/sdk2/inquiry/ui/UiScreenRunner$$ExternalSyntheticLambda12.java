package com.withpersona.sdk2.inquiry.ui;

import android.graphics.Bitmap;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiScreenRunner$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ UiScreenRunner f$0;
    public final /* synthetic */ UiComponent f$1;

    public /* synthetic */ UiScreenRunner$$ExternalSyntheticLambda12(UiComponent uiComponent, UiScreenRunner uiScreenRunner) {
        this.f$0 = uiScreenRunner;
        this.f$1 = uiComponent;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return UiScreenRunner.updateRendering$lambda$86$lambda$85$lambda$84(this.f$0, this.f$1, ((Boolean) obj).booleanValue(), (Bitmap) obj2);
    }
}
