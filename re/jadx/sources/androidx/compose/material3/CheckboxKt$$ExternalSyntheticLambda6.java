package androidx.compose.material3;

import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class CheckboxKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ CheckboxKt$$ExternalSyntheticLambda6(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return CheckboxKt.Checkbox$lambda$2$lambda$1((Function1) this.f$0, this.f$1);
            default:
                return ImagePipelineExperiments.Builder.setShouldDownscaleFrameToDrawableDimensions$lambda$19((ImagePipelineExperiments.Builder) this.f$0, this.f$1);
        }
    }
}
