package aws.sdk.kotlin.runtime;

import aws.smithy.kotlin.runtime.ErrorMetadata;
import aws.smithy.kotlin.runtime.ServiceErrorMetadata;
import aws.smithy.kotlin.runtime.ServiceException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/AwsServiceException;", "Laws/smithy/kotlin/runtime/ServiceException;", "<init>", "()V", "aws-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class AwsServiceException extends ServiceException {
    public final AwsErrorMetadata sdkErrorMetadata;

    public AwsServiceException() {
        this.sdkErrorMetadata = new AwsErrorMetadata();
    }

    public AwsServiceException(String str) {
        super(str);
        this.sdkErrorMetadata = new AwsErrorMetadata();
    }

    public AwsServiceException(String str, Exception exc) {
        super(str, exc);
        this.sdkErrorMetadata = new AwsErrorMetadata();
    }

    @Override // aws.smithy.kotlin.runtime.ServiceException, aws.smithy.kotlin.runtime.SdkBaseException
    public final ErrorMetadata getSdkErrorMetadata() {
        return this.sdkErrorMetadata;
    }

    @Override // aws.smithy.kotlin.runtime.ServiceException, aws.smithy.kotlin.runtime.SdkBaseException
    public final ServiceErrorMetadata getSdkErrorMetadata() {
        return this.sdkErrorMetadata;
    }
}
