package kotlin.reflect.jvm.internal.types;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;

/* JADX INFO: loaded from: classes20.dex */
public final class DescriptorKType$$Lambda$0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ DescriptorKType$$Lambda$0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DescriptorKType.classifier_delegate$lambda$0((DescriptorKType) this.arg$0);
            default:
                return ((ValueParameterDescriptorImpl.WithDestructuringDeclaration) this.arg$0).getDestructuringVariables();
        }
    }
}
