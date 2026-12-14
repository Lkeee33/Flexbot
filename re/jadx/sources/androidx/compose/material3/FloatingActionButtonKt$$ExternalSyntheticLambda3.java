package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class FloatingActionButtonKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FloatingActionButtonKt$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        switch (this.$r8$classId) {
            case 0:
                return FloatingActionButtonKt.FloatingActionButton_lF_WlFE$lambda$3$lambda$2(semanticsPropertyReceiver);
            default:
                return OutlinedTextFieldKt.AnonymousClass5.invoke$lambda$1$lambda$0(semanticsPropertyReceiver);
        }
    }
}
