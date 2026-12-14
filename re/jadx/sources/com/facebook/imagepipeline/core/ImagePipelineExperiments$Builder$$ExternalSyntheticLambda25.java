package com.facebook.imagepipeline.core;

import com.amazon.lastmile.mobile.network.stream.manager.StreamManagerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImagePipelineExperiments$Builder$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ ImagePipelineExperiments$Builder$$ExternalSyntheticLambda25(Object obj, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = obj;
        this.f$1 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImagePipelineExperiments.Builder.setTrackedKeysSize$lambda$29((ImagePipelineExperiments.Builder) this.f$0, this.f$1);
            default:
                return StreamManagerImpl.createOutgoingStream$lambda$0((StreamManagerImpl) this.f$0, this.f$1);
        }
    }
}
