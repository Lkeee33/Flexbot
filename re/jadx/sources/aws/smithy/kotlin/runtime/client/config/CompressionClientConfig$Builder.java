package aws.smithy.kotlin.runtime.client.config;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompressionClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface CompressionClientConfig$Builder {
    static void access$requestCompression$jd(CompressionClientConfig$Builder compressionClientConfig$Builder, Function1 block) {
        compressionClientConfig$Builder.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(compressionClientConfig$Builder.getRequestCompression());
    }

    RequestCompressionConfig$Builder getRequestCompression();
}
