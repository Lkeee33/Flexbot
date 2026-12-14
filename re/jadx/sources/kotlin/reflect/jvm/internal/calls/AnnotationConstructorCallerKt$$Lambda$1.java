package kotlin.reflect.jvm.internal.calls;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* JADX INFO: loaded from: classes20.dex */
public final class AnnotationConstructorCallerKt$$Lambda$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;
    public final Object arg$1;

    public /* synthetic */ AnnotationConstructorCallerKt$$Lambda$1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
        this.arg$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AnnotationConstructorCallerKt.createAnnotationInstance$lambda$4((Class) this.arg$0, (Map) this.arg$1);
            default:
                return DeserializedMemberScope.NoReorderImplementation.variableNames_delegate$lambda$0((DeserializedMemberScope.NoReorderImplementation) this.arg$0, (DeserializedMemberScope) this.arg$1);
        }
    }
}
