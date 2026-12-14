package com.withpersona.sdk2.camera;

import android.media.Image;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ImageToAnalyzeKt$toImageToAnalyze$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ ImageToAnalyzeKt$toImageToAnalyze$1$$ExternalSyntheticLambda0(Object obj, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = obj;
        this.f$1 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImageToAnalyzeKt.AnonymousClass1.inputImage_delegate$lambda$0((Image) this.f$0, this.f$1);
            default:
                return ImagePipelineExperiments.Builder.setMaxBitmapDimension$lambda$14((ImagePipelineExperiments.Builder) this.f$0, this.f$1);
        }
    }
}
