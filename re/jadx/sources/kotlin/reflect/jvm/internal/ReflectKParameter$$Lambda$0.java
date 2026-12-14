package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* JADX INFO: loaded from: classes20.dex */
public final class ReflectKParameter$$Lambda$0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ ReflectKParameter$$Lambda$0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ReflectKParameter.annotations_delegate$lambda$0((ReflectKParameter) this.arg$0);
            default:
                return DeserializedMemberScope.NoReorderImplementation.declaredFunctions_delegate$lambda$0((DeserializedMemberScope.NoReorderImplementation) this.arg$0);
        }
    }
}
