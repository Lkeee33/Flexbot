package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;

/* JADX INFO: loaded from: classes20.dex */
public final class NewCapturedTypeConstructor$$Lambda$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ NewCapturedTypeConstructor$$Lambda$1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return NewCapturedTypeConstructor._init_$lambda$0((List) this.arg$0);
            default:
                return LazyPackageViewDescriptorImpl.fragments_delegate$lambda$0((LazyPackageViewDescriptorImpl) this.arg$0);
        }
    }
}
