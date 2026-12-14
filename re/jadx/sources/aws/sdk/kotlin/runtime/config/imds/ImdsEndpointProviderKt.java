package aws.sdk.kotlin.runtime.config.imds;

import aws.smithy.kotlin.runtime.client.endpoints.Endpoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsEndpointProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImdsEndpointProviderKt {
    public static final String EC2_METADATA_SERVICE_ENDPOINT_MODE_PROFILE_KEY = "ec2_metadata_service_endpoint_mode";
    public static final String EC2_METADATA_SERVICE_ENDPOINT_PROFILE_KEY = "ec2_metadata_service_endpoint";

    public static final Endpoint toEndpoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Endpoint(str);
    }
}
