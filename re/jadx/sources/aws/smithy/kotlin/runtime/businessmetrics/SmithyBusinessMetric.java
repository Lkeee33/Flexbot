package aws.smithy.kotlin.runtime.businessmetrics;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BusinessMetricsUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Laws/smithy/kotlin/runtime/businessmetrics/SmithyBusinessMetric;", "Laws/smithy/kotlin/runtime/businessmetrics/BusinessMetric;", "", "", "identifier", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getIdentifier", "WAITER", "PAGINATOR", "RETRY_MODE_STANDARD", "RETRY_MODE_ADAPTIVE", "GZIP_REQUEST_COMPRESSION", "PROTOCOL_RPC_V2_CBOR", "SERVICE_ENDPOINT_OVERRIDE", "ACCOUNT_ID_BASED_ENDPOINT", "ACCOUNT_ID_MODE_PREFERRED", "ACCOUNT_ID_MODE_DISABLED", "ACCOUNT_ID_MODE_REQUIRED", "SIGV4A_SIGNING", "RESOLVED_ACCOUNT_ID", "FLEXIBLE_CHECKSUMS_REQ_CRC32", "FLEXIBLE_CHECKSUMS_REQ_CRC32C", "FLEXIBLE_CHECKSUMS_REQ_SHA1", "FLEXIBLE_CHECKSUMS_REQ_SHA256", "FLEXIBLE_CHECKSUMS_REQ_WHEN_SUPPORTED", "FLEXIBLE_CHECKSUMS_REQ_WHEN_REQUIRED", "FLEXIBLE_CHECKSUMS_RES_WHEN_SUPPORTED", "FLEXIBLE_CHECKSUMS_RES_WHEN_REQUIRED", "BEARER_SERVICE_ENV_VARS", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SmithyBusinessMetric implements BusinessMetric {
    WAITER("B"),
    PAGINATOR("C"),
    RETRY_MODE_STANDARD("E"),
    RETRY_MODE_ADAPTIVE("F"),
    GZIP_REQUEST_COMPRESSION("L"),
    PROTOCOL_RPC_V2_CBOR("M"),
    SERVICE_ENDPOINT_OVERRIDE("N"),
    ACCOUNT_ID_BASED_ENDPOINT("O"),
    ACCOUNT_ID_MODE_PREFERRED("P"),
    ACCOUNT_ID_MODE_DISABLED("Q"),
    ACCOUNT_ID_MODE_REQUIRED("R"),
    SIGV4A_SIGNING("S"),
    RESOLVED_ACCOUNT_ID(ExifInterface.GPS_DIRECTION_TRUE),
    FLEXIBLE_CHECKSUMS_REQ_CRC32("U"),
    FLEXIBLE_CHECKSUMS_REQ_CRC32C(ExifInterface.GPS_MEASUREMENT_INTERRUPTED),
    FLEXIBLE_CHECKSUMS_REQ_SHA1("X"),
    FLEXIBLE_CHECKSUMS_REQ_SHA256("Y"),
    FLEXIBLE_CHECKSUMS_REQ_WHEN_SUPPORTED("Z"),
    FLEXIBLE_CHECKSUMS_REQ_WHEN_REQUIRED("a"),
    FLEXIBLE_CHECKSUMS_RES_WHEN_SUPPORTED("b"),
    FLEXIBLE_CHECKSUMS_RES_WHEN_REQUIRED("c"),
    BEARER_SERVICE_ENV_VARS("3");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String identifier;

    SmithyBusinessMetric(String str) {
        this.identifier = str;
    }

    public static EnumEntries<SmithyBusinessMetric> getEntries() {
        return $ENTRIES;
    }

    @Override // aws.smithy.kotlin.runtime.businessmetrics.BusinessMetric
    public String getIdentifier() {
        return this.identifier;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getIdentifier();
    }
}
