package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: classes20.dex */
public final class KotlinKProperty0$$Lambda$0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ KotlinKProperty0$$Lambda$0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KotlinKProperty0.getter_delegate$lambda$0((KotlinKProperty0) this.arg$0);
            default:
                return DeserializedClassDescriptor.EnumEntryClassDescriptors.enumMemberNames$lambda$0((DeserializedClassDescriptor.EnumEntryClassDescriptors) this.arg$0);
        }
    }
}
