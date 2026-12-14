package aws.smithy.kotlin.runtime.serde;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface StructSerializer extends PrimitiveSerializer {
    void endStruct();

    void field(SdkFieldDescriptor sdkFieldDescriptor, double d2);

    void field(SdkFieldDescriptor sdkFieldDescriptor, int i2);

    void field(SdkFieldDescriptor sdkFieldDescriptor, long j2);

    void field(SdkFieldDescriptor sdkFieldDescriptor, SdkSerializableLambda sdkSerializableLambda);

    void field(SdkFieldDescriptor sdkFieldDescriptor, String str);

    void field(SdkFieldDescriptor sdkFieldDescriptor, boolean z2);

    void field(SdkFieldDescriptor sdkFieldDescriptor, byte[] bArr);

    void listField(SdkFieldDescriptor sdkFieldDescriptor, Function1<? super ListSerializer, Unit> function1);

    void mapField(SdkFieldDescriptor sdkFieldDescriptor, Function1<? super MapSerializer, Unit> function1);
}
