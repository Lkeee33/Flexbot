package kotlin.reflect.jvm.internal;

import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* JADX INFO: loaded from: classes20.dex */
public final class KotlinKProperty1$$Lambda$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Function arg$0;

    public /* synthetic */ KotlinKProperty1$$Lambda$1(Function function, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = function;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((KotlinKProperty1) this.arg$0).computeDelegateSource();
            default:
                return DeserializedMemberScope.classNames_delegate$lambda$0((Function0) this.arg$0);
        }
    }
}
