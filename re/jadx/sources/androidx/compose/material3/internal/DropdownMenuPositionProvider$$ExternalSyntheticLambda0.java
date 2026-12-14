package androidx.compose.material3.internal;

import androidx.compose.ui.unit.IntRect;
import com.amazon.rabbit.platform.tasks.taskhandlers.ComparisonOperationType;
import com.amazon.rabbit.platform.tasks.taskhandlers.Predicate;
import com.withpersona.sdk2.jsonlogic.operations.logic.equals.strict.NotStrictEquals;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class DropdownMenuPositionProvider$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DropdownMenuPositionProvider$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return DropdownMenuPositionProvider._init_$lambda$1((IntRect) obj, (IntRect) obj2);
            case 1:
                return ComparisonOperationType._init_$lambda$4((Predicate) obj, ((Boolean) obj2).booleanValue());
            default:
                return Boolean.valueOf(NotStrictEquals.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
    }
}
