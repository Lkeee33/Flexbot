package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* JADX INFO: loaded from: classes20.dex */
public final class KClassImpl$Data$$Lambda$4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final TypeConstructorMarker arg$0;

    public /* synthetic */ KClassImpl$Data$$Lambda$4(TypeConstructorMarker typeConstructorMarker, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = typeConstructorMarker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KClassImpl.Data.qualifiedName_delegate$lambda$0((KClassImpl) this.arg$0);
            default:
                return IntegerLiteralTypeConstructor.supertypes_delegate$lambda$0((IntegerLiteralTypeConstructor) this.arg$0);
        }
    }
}
