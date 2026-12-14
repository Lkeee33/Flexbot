package aws.sdk.kotlin.runtime.config.imds;

import aws.sdk.kotlin.runtime.AwsServiceException;
import aws.smithy.kotlin.runtime.http.HttpStatusCode;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsClient.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EC2MetadataError extends AwsServiceException {
    public final HttpStatusCode status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EC2MetadataError(HttpStatusCode status, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = status;
        status.getClass();
    }

    @Deprecated
    public static /* synthetic */ void getStatusCode$annotations() {
    }
}
