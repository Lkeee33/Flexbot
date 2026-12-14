package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SurfaceKt$Surface$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SurfaceKt$Surface$1$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        switch (this.$r8$classId) {
            case 0:
                return SurfaceKt$Surface$1.invoke$lambda$2$lambda$1(semanticsPropertyReceiver);
            default:
                return FloatingActionButtonKt$ExtendedFloatingActionButton$5.invoke$lambda$12$lambda$8$lambda$7(semanticsPropertyReceiver);
        }
    }
}
