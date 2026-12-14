package androidx.compose.ui.text;

import androidx.compose.material3.ExposedDropdownMenuPositionProvider;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.unit.IntRect;
import aws.smithy.kotlin.runtime.time.ParsersKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda31 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda31(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.HyphensSaver$lambda$0((SaverScope) obj, (Hyphens) obj2);
            case 1:
                return ExposedDropdownMenuPositionProvider._init_$lambda$1((IntRect) obj, (IntRect) obj2);
            case 2:
                return ParsersKt.tzOffsetSecIso8601$lambda$5((String) obj, ((Integer) obj2).intValue());
            default:
                return ThreadContextKt.countAll$lambda$0(obj, (CoroutineContext.Element) obj2);
        }
    }
}
