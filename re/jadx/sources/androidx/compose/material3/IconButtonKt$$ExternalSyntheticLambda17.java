package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda17 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ IconButtonKt$$ExternalSyntheticLambda17(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        switch (this.$r8$classId) {
            case 0:
                return IconButtonKt.FilledIconToggleButton$lambda$12$lambda$11(semanticsPropertyReceiver);
            default:
                return DateInputKt.AnonymousClass3.invoke$lambda$1$lambda$0(semanticsPropertyReceiver);
        }
    }
}
