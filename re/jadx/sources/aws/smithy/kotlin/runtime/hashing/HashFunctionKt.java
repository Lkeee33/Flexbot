package aws.smithy.kotlin.runtime.hashing;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.ClientException;
import aws.smithy.kotlin.runtime.businessmetrics.BusinessMetric;
import aws.smithy.kotlin.runtime.businessmetrics.SmithyBusinessMetric;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HashFunction.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HashFunctionKt {
    public static /* synthetic */ void HashSupplier$annotations() {
    }

    public static final byte[] hash(HashFunction fn, byte[] input) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        Intrinsics.checkNotNullParameter(input, "input");
        HashFunction.update$default(fn, input, 0, 0, 6, null);
        return fn.digest();
    }

    public static final byte[] hash(byte[] bArr, HashFunction fn) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(fn, "fn");
        return hash(fn, bArr);
    }

    public static final byte[] hash(byte[] bArr, Function0<? extends HashFunction> hashSupplier) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(hashSupplier, "hashSupplier");
        return hash(hashSupplier.invoke(), bArr);
    }

    public static final boolean isSupportedForFlexibleChecksums(HashFunction hashFunction) {
        Intrinsics.checkNotNullParameter(hashFunction, "<this>");
        return (hashFunction instanceof Crc32) || (hashFunction instanceof Crc32c) || (hashFunction instanceof Sha1) || (hashFunction instanceof Sha256);
    }

    public static /* synthetic */ void isSupportedForFlexibleChecksums$annotations(HashFunction hashFunction) {
    }

    public static final String resolveChecksumAlgorithmHeaderName(HashFunction hashFunction) {
        Intrinsics.checkNotNullParameter(hashFunction, "<this>");
        if (hashFunction instanceof Crc32) {
            return "x-amz-checksum-crc32";
        }
        if (hashFunction instanceof Crc32c) {
            return "x-amz-checksum-crc32c";
        }
        if (hashFunction instanceof Sha1) {
            return "x-amz-checksum-sha1";
        }
        if (hashFunction instanceof Sha256) {
            return "x-amz-checksum-sha256";
        }
        if (hashFunction instanceof Md5) {
            return "Content-MD5";
        }
        throw new ClientException("Checksum algorithm is not supported: " + Reflection.getOrCreateKotlinClass(hashFunction.getClass()).getSimpleName());
    }

    public static final String resolveChecksumAlgorithmHeaderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return resolveChecksumAlgorithmHeaderName(toHashFunctionOrThrow(str));
    }

    public static final BusinessMetric toBusinessMetric(HashFunction hashFunction) {
        Intrinsics.checkNotNullParameter(hashFunction, "<this>");
        if (hashFunction instanceof Crc32) {
            return SmithyBusinessMetric.FLEXIBLE_CHECKSUMS_REQ_CRC32;
        }
        if (hashFunction instanceof Crc32c) {
            return SmithyBusinessMetric.FLEXIBLE_CHECKSUMS_REQ_CRC32C;
        }
        if (hashFunction instanceof Sha1) {
            return SmithyBusinessMetric.FLEXIBLE_CHECKSUMS_REQ_SHA1;
        }
        if (hashFunction instanceof Sha256) {
            return SmithyBusinessMetric.FLEXIBLE_CHECKSUMS_REQ_SHA256;
        }
        throw new IllegalStateException("Checksum was calculated using an unsupported hash function: " + Reflection.getOrCreateKotlinClass(hashFunction.getClass()).getSimpleName());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final HashFunction toHashFunction(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1352399984:
                if (lowerCase.equals("crc32c")) {
                    return new Crc32c();
                }
                return null;
            case -903629273:
                if (lowerCase.equals("sha256")) {
                    return new Sha256();
                }
                return null;
            case 107902:
                if (lowerCase.equals(MetricsConfigurationConstants.MD5_KEY)) {
                    return new Md5();
                }
                return null;
            case 3528965:
                if (lowerCase.equals("sha1")) {
                    return new Sha1();
                }
                return null;
            case 94921523:
                if (lowerCase.equals("crc32")) {
                    return new Crc32();
                }
                return null;
            default:
                return null;
        }
    }

    public static final HashFunction toHashFunctionOrThrow(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        HashFunction hashFunction = toHashFunction(str);
        if (hashFunction != null) {
            return hashFunction;
        }
        throw new ClientException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Checksum algorithm is not supported: ", str));
    }
}
