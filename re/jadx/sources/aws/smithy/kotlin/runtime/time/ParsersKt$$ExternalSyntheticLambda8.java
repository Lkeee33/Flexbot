package aws.smithy.kotlin.runtime.time;

import androidx.compose.material.BottomDrawerState;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ParsersKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ParsersKt$$ExternalSyntheticLambda8(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ParsersKt.iso8601Time$lambda$6((String) obj, ((Integer) obj2).intValue());
            default:
                return BottomDrawerState.Companion.Saver$lambda$0((SaverScope) obj, (BottomDrawerState) obj2);
        }
    }
}
