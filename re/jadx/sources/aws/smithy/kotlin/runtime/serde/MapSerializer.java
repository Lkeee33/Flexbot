package aws.smithy.kotlin.runtime.serde;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MapSerializer extends PrimitiveSerializer {
    void entry(String str, SdkSerializable sdkSerializable);

    void entry(String str, String str2);

    void listEntry(String str, SdkFieldDescriptor sdkFieldDescriptor, Function1<? super ListSerializer, Unit> function1);
}
