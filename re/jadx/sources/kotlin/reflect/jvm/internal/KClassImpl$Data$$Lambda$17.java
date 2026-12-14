package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl;

/* JADX INFO: loaded from: classes20.dex */
public final class KClassImpl$Data$$Lambda$17 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ KClassImpl$Data$$Lambda$17(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KClassImpl.Data.allNonStaticMembers_delegate$lambda$0((KClassImpl.Data) this.arg$0);
            default:
                return DescriptorRendererImpl.functionTypeAnnotationsRenderer_delegate$lambda$0((DescriptorRendererImpl) this.arg$0);
        }
    }
}
