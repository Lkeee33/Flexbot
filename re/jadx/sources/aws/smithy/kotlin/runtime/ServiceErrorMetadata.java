package aws.smithy.kotlin.runtime;

import aws.smithy.kotlin.runtime.collections.AttributeKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Laws/smithy/kotlin/runtime/ServiceErrorMetadata;", "Laws/smithy/kotlin/runtime/ErrorMetadata;", "<init>", "()V", "Companion", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ServiceErrorMetadata extends ErrorMetadata {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final AttributeKey<String> ErrorCode = new AttributeKey<>("aws.smithy.kotlin#ErrorCode");
    private static final AttributeKey<String> ErrorMessage = new AttributeKey<>("aws.smithy.kotlin#ErrorMessage");
    private static final AttributeKey<ServiceException.ErrorType> ErrorType = new AttributeKey<>("aws.smithy.kotlin#ErrorType");
    private static final AttributeKey<ProtocolResponse> ProtocolResponse = new AttributeKey<>("aws.smithy.kotlin#ProtocolResponse");
    private static final AttributeKey<String> RequestId = new AttributeKey<>("aws.smithy.kotlin#RequestId");

    /* JADX INFO: compiled from: Exceptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/ServiceErrorMetadata$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public final String getErrorCode() {
        return (String) this.attributes.getOrNull(ErrorCode);
    }

    public final String getErrorMessage() {
        return (String) this.attributes.getOrNull(ErrorMessage);
    }

    public final ServiceException.ErrorType getErrorType() {
        ServiceException.ErrorType errorType = (ServiceException.ErrorType) this.attributes.getOrNull(ErrorType);
        return errorType == null ? ServiceException.ErrorType.Unknown : errorType;
    }

    public final ProtocolResponse getProtocolResponse() {
        ProtocolResponse protocolResponse = (ProtocolResponse) this.attributes.getOrNull(ProtocolResponse);
        return protocolResponse == null ? EmptyProtocolResponse.INSTANCE : protocolResponse;
    }

    public final String getRequestId() {
        return (String) this.attributes.getOrNull(RequestId);
    }
}
