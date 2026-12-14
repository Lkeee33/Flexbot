package com.amazon.rabbit.android.app.platform;

import com.facebook.common.webp.WebpBitmapFactory;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class InjectRabbitAppComponent$$ExternalSyntheticLambda88 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ InjectRabbitAppComponent$$ExternalSyntheticLambda88(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return InjectRabbitAppComponent._get_connectedDevicesController_$lambda$0$0$2$1$0((InjectRabbitAppComponent) this.f$0, (Ref$ObjectRef) this.f$1);
            default:
                return ImagePipelineExperiments.Builder.setWebpBitmapFactory$lambda$10((ImagePipelineExperiments.Builder) this.f$0, (WebpBitmapFactory) this.f$1);
        }
    }
}
