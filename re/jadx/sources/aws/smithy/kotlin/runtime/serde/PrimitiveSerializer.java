package aws.smithy.kotlin.runtime.serde;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface PrimitiveSerializer {
    void serializeSdkSerializable(SdkSerializable sdkSerializable);

    void serializeString(String str);
}
