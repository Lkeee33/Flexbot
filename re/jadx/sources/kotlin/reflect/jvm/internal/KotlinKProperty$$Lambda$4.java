package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* JADX INFO: loaded from: classes20.dex */
public final class KotlinKProperty$$Lambda$4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final Object arg$0;

    public /* synthetic */ KotlinKProperty$$Lambda$4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.arg$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return KotlinKProperty.javaField_delegate$lambda$0((KotlinKProperty) this.arg$0);
            default:
                return DeserializedClassDescriptor.DeserializedClassMemberScope._init_$lambda$0$0((ArrayList) this.arg$0);
        }
    }
}
