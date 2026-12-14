package aws.smithy.kotlin.runtime.auth.awssigning;

import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProvider;
import aws.smithy.kotlin.runtime.collections.AttributeKey;
import aws.smithy.kotlin.runtime.time.Instant;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: AwsSigningAttributes.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\tR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\tR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\tR#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0007\u001a\u0004\b#\u0010\tR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\tR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010\tR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010\tR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\t¨\u0006-"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/AwsSigningAttributes;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/collections/AttributeKey;", "Laws/smithy/kotlin/runtime/auth/awssigning/AwsSigner;", "Signer", "Laws/smithy/kotlin/runtime/collections/AttributeKey;", "getSigner", "()Laws/smithy/kotlin/runtime/collections/AttributeKey;", "", "SigningRegion", "getSigningRegion", "", "SigningRegionSet", "getSigningRegionSet", "ConfigSigningRegionSet", "getConfigSigningRegionSet", "SigningService", "getSigningService", "Laws/smithy/kotlin/runtime/time/Instant;", "SigningDate", "getSigningDate", "Laws/smithy/kotlin/runtime/auth/awscredentials/CredentialsProvider;", "CredentialsProvider", "getCredentialsProvider", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification;", "HashSpecification", "getHashSpecification", "Laws/smithy/kotlin/runtime/auth/awssigning/AwsSignedBodyHeader;", "SignedBodyHeader", "getSignedBodyHeader", "Lkotlinx/coroutines/CompletableDeferred;", "", "RequestSignature", "getRequestSignature", "", "UseDoubleUriEncode", "getUseDoubleUriEncode", "NormalizeUriPath", "getNormalizeUriPath", "EnableAwsChunked", "getEnableAwsChunked", "OmitSessionToken", "getOmitSessionToken", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AwsSigningAttributes {
    public static final AwsSigningAttributes INSTANCE = new AwsSigningAttributes();
    private static final AttributeKey<AwsSigner> Signer = new AttributeKey<>("aws.smithy.kotlin.signing#Signer");
    private static final AttributeKey<String> SigningRegion = new AttributeKey<>("aws.smithy.kotlin.signing#AwsSigningRegion");
    private static final AttributeKey<Set<String>> SigningRegionSet = new AttributeKey<>("aws.smithy.kotlin.signing#AwsSigningRegionSet");
    private static final AttributeKey<Set<String>> ConfigSigningRegionSet = new AttributeKey<>("aws.smithy.kotlin.signing#ConfigSigningRegionSet");
    private static final AttributeKey<String> SigningService = new AttributeKey<>("aws.smithy.kotlin.signing#AwsSigningService");
    private static final AttributeKey<Instant> SigningDate = new AttributeKey<>("aws.smithy.kotlin.signing#SigningDate");
    private static final AttributeKey<CredentialsProvider> CredentialsProvider = new AttributeKey<>("aws.smithy.kotlin.signing#CredentialsProvider");
    private static final AttributeKey<HashSpecification> HashSpecification = new AttributeKey<>("aws.smithy.kotlin.signing#HashSpecification");
    private static final AttributeKey<AwsSignedBodyHeader> SignedBodyHeader = new AttributeKey<>("aws.smithy.kotlin.signing#SignedBodyHeader");
    private static final AttributeKey<CompletableDeferred<byte[]>> RequestSignature = new AttributeKey<>("aws.smithy.kotlin.signing#RequestSignature");
    private static final AttributeKey<Boolean> UseDoubleUriEncode = new AttributeKey<>("aws.smithy.kotlin.signing#UseDoubleUriEncode");
    private static final AttributeKey<Boolean> NormalizeUriPath = new AttributeKey<>("aws.smithy.kotlin.signing#NormalizeUriPath");
    private static final AttributeKey<Boolean> EnableAwsChunked = new AttributeKey<>("aws.smithy.kotlin.signing#EnableAwsChunked");
    private static final AttributeKey<Boolean> OmitSessionToken = new AttributeKey<>("aws.smithy.kotlin.signing#OmitSessionToken");

    private AwsSigningAttributes() {
    }

    public static AttributeKey getConfigSigningRegionSet() {
        return ConfigSigningRegionSet;
    }

    public static AttributeKey getCredentialsProvider() {
        return CredentialsProvider;
    }

    public static AttributeKey getEnableAwsChunked() {
        return EnableAwsChunked;
    }

    public static AttributeKey getHashSpecification() {
        return HashSpecification;
    }

    public static AttributeKey getNormalizeUriPath() {
        return NormalizeUriPath;
    }

    public static AttributeKey getOmitSessionToken() {
        return OmitSessionToken;
    }

    public static AttributeKey getRequestSignature() {
        return RequestSignature;
    }

    public static AttributeKey getSignedBodyHeader() {
        return SignedBodyHeader;
    }

    public static AttributeKey getSigningDate() {
        return SigningDate;
    }

    public static AttributeKey getSigningRegion() {
        return SigningRegion;
    }

    public static AttributeKey getSigningRegionSet() {
        return SigningRegionSet;
    }

    public static AttributeKey getSigningService() {
        return SigningService;
    }

    public static AttributeKey getUseDoubleUriEncode() {
        return UseDoubleUriEncode;
    }
}
