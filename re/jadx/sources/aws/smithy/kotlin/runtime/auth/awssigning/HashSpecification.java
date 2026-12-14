package aws.smithy.kotlin.runtime.auth.awssigning;

import kotlin.Metadata;

/* JADX INFO: compiled from: HashSpecification.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification;", "", "<init>", "()V", "CalculateFromPayload", "HashLiteral", "UnsignedPayload", "EmptyBody", "StreamingAws4HmacSha256Payload", "StreamingAws4HmacSha256PayloadWithTrailers", "StreamingUnsignedPayloadWithTrailers", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$CalculateFromPayload;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HashSpecification {

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$CalculateFromPayload;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CalculateFromPayload extends HashSpecification {
        public static final CalculateFromPayload INSTANCE = new CalculateFromPayload();

        private CalculateFromPayload() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$EmptyBody;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EmptyBody extends HashLiteral {
        public static final EmptyBody INSTANCE = new EmptyBody();

        private EmptyBody() {
            super("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855");
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    public static abstract class HashLiteral extends HashSpecification {
        public final String hash;

        public HashLiteral(String str) {
            super(0);
            this.hash = str;
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$StreamingAws4HmacSha256Payload;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StreamingAws4HmacSha256Payload extends HashLiteral {
        public static final StreamingAws4HmacSha256Payload INSTANCE = new StreamingAws4HmacSha256Payload();

        private StreamingAws4HmacSha256Payload() {
            super("STREAMING-AWS4-HMAC-SHA256-PAYLOAD");
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$StreamingAws4HmacSha256PayloadWithTrailers;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StreamingAws4HmacSha256PayloadWithTrailers extends HashLiteral {
        public static final StreamingAws4HmacSha256PayloadWithTrailers INSTANCE = new StreamingAws4HmacSha256PayloadWithTrailers();

        private StreamingAws4HmacSha256PayloadWithTrailers() {
            super("STREAMING-AWS4-HMAC-SHA256-PAYLOAD-TRAILER");
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$StreamingUnsignedPayloadWithTrailers;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StreamingUnsignedPayloadWithTrailers extends HashLiteral {
        public static final StreamingUnsignedPayloadWithTrailers INSTANCE = new StreamingUnsignedPayloadWithTrailers();

        private StreamingUnsignedPayloadWithTrailers() {
            super("STREAMING-UNSIGNED-PAYLOAD-TRAILER");
        }
    }

    /* JADX INFO: compiled from: HashSpecification.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$UnsignedPayload;", "Laws/smithy/kotlin/runtime/auth/awssigning/HashSpecification$HashLiteral;", "<init>", "()V", "aws-signing-common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnsignedPayload extends HashLiteral {
        public static final UnsignedPayload INSTANCE = new UnsignedPayload();

        private UnsignedPayload() {
            super("UNSIGNED-PAYLOAD");
        }
    }

    private HashSpecification() {
    }

    public /* synthetic */ HashSpecification(int i2) {
        this();
    }
}
