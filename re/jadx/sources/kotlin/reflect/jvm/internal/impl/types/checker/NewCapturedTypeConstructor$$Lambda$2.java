package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;

/* JADX INFO: loaded from: classes20.dex */
public final class NewCapturedTypeConstructor$$Lambda$2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ NewCapturedTypeConstructor$$Lambda$2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NewCapturedTypeConstructor.initializeSupertypes$lambda$1((List) this.arg$0);
            default:
                return Boolean.valueOf(LazyPackageViewDescriptorImpl.empty_delegate$lambda$0((LazyPackageViewDescriptorImpl) this.arg$0));
        }
    }
}
