package kotlin.reflect.jvm.internal.impl.types;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;

/* JADX INFO: loaded from: classes20.dex */
public final class AbstractTypeConstructor$$Lambda$3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ AbstractTypeConstructor$$Lambda$3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AbstractTypeConstructor.supertypes$lambda$2$0((AbstractTypeConstructor) this.arg$0, (TypeConstructor) obj);
            default:
                return JvmBuiltInsCustomizer.deprecationForSomeOfTheListMethods$lambda$0((JvmBuiltInsCustomizer) this.arg$0, (Pair) obj);
        }
    }
}
