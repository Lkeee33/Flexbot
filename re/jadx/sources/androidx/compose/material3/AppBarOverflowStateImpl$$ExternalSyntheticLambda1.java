package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AppBarOverflowStateImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AppBarOverflowStateImpl$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AppBarOverflowStateImpl.Saver$lambda$2((List) obj);
            default:
                return TimePickerKt.C09531.invoke$lambda$1$lambda$0((SemanticsPropertyReceiver) obj);
        }
    }
}
