package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;

/* JADX INFO: loaded from: classes20.dex */
public final class KDeclarationContainerImpl$Data$$Lambda$0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ KDeclarationContainerImpl$Data$$Lambda$0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KDeclarationContainerImpl.Data.moduleData_delegate$lambda$0((KDeclarationContainerImpl) this.arg$0);
            default:
                return SubstitutingScope._allDescriptors_delegate$lambda$0((SubstitutingScope) this.arg$0);
        }
    }
}
