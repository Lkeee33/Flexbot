package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class BoundingBox$$ExternalSyntheticOutline0 {
    public static Logger m(Function0 function0, String str, int i2, String str2) {
        Intrinsics.checkNotNullParameter(function0, str);
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.reifiedOperationMarker(i2, str2);
        return platformLogger;
    }

    public static StringBuilder m(StringBuilder sb, Float f2, char c2, StringBuilder sb2, String str) {
        sb.append(f2);
        sb.append(c2);
        sb2.append(sb.toString());
        return new StringBuilder(str);
    }
}
