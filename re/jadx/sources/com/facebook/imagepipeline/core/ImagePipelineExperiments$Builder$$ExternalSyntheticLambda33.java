package com.facebook.imagepipeline.core;

import com.amazon.rabbit.android.presentation.stops.removal.RejectReasonActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImagePipelineExperiments$Builder$$ExternalSyntheticLambda33 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ ImagePipelineExperiments$Builder$$ExternalSyntheticLambda33(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImagePipelineExperiments.Builder.setEnsureTranscoderLibraryLoaded$lambda$26((ImagePipelineExperiments.Builder) this.f$0, this.f$1);
            default:
                return ((RejectReasonActivity) this.f$0).lambda$showReattemptDialog$3(this.f$1);
        }
    }
}
