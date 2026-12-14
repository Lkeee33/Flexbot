package aws.smithy.kotlin.runtime.client.config;

import aws.smithy.kotlin.runtime.compression.Gzip;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: CompressionClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"aws/smithy/kotlin/runtime/client/config/RequestCompressionConfig$Builder", "", "<init>", "()V", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequestCompressionConfig$Builder {
    public final List<Gzip> compressionAlgorithms = CollectionsKt__CollectionsKt.mutableListOf(new Gzip());
    public Boolean disableRequestCompression;
    public Long requestMinCompressionSizeBytes;
}
