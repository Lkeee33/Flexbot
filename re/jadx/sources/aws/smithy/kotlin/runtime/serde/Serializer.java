package aws.smithy.kotlin.runtime.serde;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Serializer extends PrimitiveSerializer {
    StructSerializer beginStruct(SdkObjectDescriptor sdkObjectDescriptor);

    byte[] toByteArray();
}
