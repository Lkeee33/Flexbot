package com.google.common.base;

import androidx.activity.result.ActivityResultCallback;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import com.amazon.rabbit.incidentreport.presentation.PhotoUploadCaptureRenderer;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class Splitter$$ExternalSyntheticLambda3 implements DoubleFunction, ActivityResultCallback, Splitter.Strategy {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Splitter$$ExternalSyntheticLambda3(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return Rgb._init_$lambda$1((Function1) this.f$0, d2);
    }

    @Override // com.google.common.base.Splitter.Strategy
    public Iterator iterator(Splitter splitter, CharSequence charSequence) {
        return Splitter.lambda$onPatternInternal$2((CommonPattern) this.f$0, splitter, charSequence);
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        PhotoUploadCaptureRenderer.inflateViewBinding$lambda$1((PhotoUploadCaptureRenderer) this.f$0, (List) obj);
    }
}
