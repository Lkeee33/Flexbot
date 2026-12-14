package aws.smithy.kotlin.runtime.time;

import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ParsersKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ParsersKt$$ExternalSyntheticLambda10(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return ParsersKt.rfc5322Time$lambda$12((String) obj, ((Integer) obj2).intValue());
            case 1:
                return ModalBottomSheetState.Companion.Saver$lambda$0((SaverScope) obj, (ModalBottomSheetState) obj2);
            default:
                return SliderState.Companion.Saver$lambda$0((SaverScope) obj, (SliderState) obj2);
        }
    }
}
