package androidx.compose.material3;

import androidx.compose.ui.focus.FocusRequester;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ExposedDropdownMenuKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ExposedDropdownMenuKt$$ExternalSyntheticLambda3(ImagePipelineExperiments.Builder builder, boolean z2) {
        this.f$1 = builder;
        this.f$0 = z2;
    }

    public /* synthetic */ ExposedDropdownMenuKt$$ExternalSyntheticLambda3(boolean z2, FocusRequester focusRequester) {
        this.f$0 = z2;
        this.f$1 = focusRequester;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ExposedDropdownMenuKt.ExposedDropdownMenuBox$lambda$20$lambda$19(this.f$0, (FocusRequester) this.f$1);
            default:
                return ImagePipelineExperiments.Builder.setDownsampleIfLargeBitmap$lambda$24((ImagePipelineExperiments.Builder) this.f$1, this.f$0);
        }
    }
}
