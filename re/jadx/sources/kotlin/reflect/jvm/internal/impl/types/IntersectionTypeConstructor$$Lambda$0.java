package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: classes20.dex */
public final class IntersectionTypeConstructor$$Lambda$0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ IntersectionTypeConstructor$$Lambda$0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return IntersectionTypeConstructor.makeDebugNameForIntersectionType$lambda$2((Function1) this.arg$0, (KotlinType) obj);
            default:
                return JvmBuiltInsCustomizer.isMutabilityViolation$lambda$1((JvmBuiltInsCustomizer) this.arg$0, (CallableMemberDescriptor) obj);
        }
    }
}
