package androidx.compose.animation.core;

import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Motion$$ExternalSyntheticOutline0 {
    public static SdkObjectDescriptor.Builder m(SdkFieldDescriptor sdkFieldDescriptor, SdkFieldDescriptor sdkFieldDescriptor2, SdkFieldDescriptor sdkFieldDescriptor3) {
        SdkObjectDescriptor.Builder builder = new SdkObjectDescriptor.Builder();
        builder.field(sdkFieldDescriptor);
        builder.field(sdkFieldDescriptor2);
        builder.field(sdkFieldDescriptor3);
        return builder;
    }

    public static String m(String str, int i2, StringBuilder sb) {
        sb.append(Integer.toHexString(i2));
        sb.append(str);
        return sb.toString();
    }

    public static String m(String str, long j2, char c2) {
        return str + j2 + c2;
    }
}
