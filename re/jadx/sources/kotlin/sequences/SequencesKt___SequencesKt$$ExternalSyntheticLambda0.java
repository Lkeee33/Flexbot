package kotlin.sequences;

import com.withpersona.sdk2.jsonlogic.operations.numeric.compare.LessThan;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class SequencesKt___SequencesKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SequencesKt___SequencesKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return TuplesKt.to(obj, obj2);
            default:
                return Boolean.valueOf(LessThan.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
    }
}
