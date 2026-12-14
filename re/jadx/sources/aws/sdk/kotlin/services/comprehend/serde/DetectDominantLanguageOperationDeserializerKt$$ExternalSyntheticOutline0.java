package aws.sdk.kotlin.services.comprehend.serde;

import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.json.JsonDeserializer;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0 {
    public static StringBuilder m(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j2);
        return sb;
    }

    public static ArrayList m(JsonDeserializer jsonDeserializer, SdkFieldDescriptor sdkFieldDescriptor) {
        jsonDeserializer.deserializeList(sdkFieldDescriptor);
        return new ArrayList();
    }
}
