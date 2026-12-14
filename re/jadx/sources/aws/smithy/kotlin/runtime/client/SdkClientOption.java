package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.collections.AttributeKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: SdkClientOption.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Laws/smithy/kotlin/runtime/client/SdkClientOption;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/collections/AttributeKey;", "", "OperationName", "Laws/smithy/kotlin/runtime/collections/AttributeKey;", "getOperationName", "()Laws/smithy/kotlin/runtime/collections/AttributeKey;", "ServiceName", "getServiceName", "ClientName", "getClientName", "Laws/smithy/kotlin/runtime/client/IdempotencyTokenProvider;", "IdempotencyTokenProvider", "getIdempotencyTokenProvider", "Laws/smithy/kotlin/runtime/client/LogMode;", "LogMode", "getLogMode", "", "EndpointDiscoveryEnabled", "getEndpointDiscoveryEnabled", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SdkClientOption {
    public static final SdkClientOption INSTANCE = new SdkClientOption();
    private static final AttributeKey<String> OperationName = new AttributeKey<>("aws.smithy.kotlin#OperationName");
    private static final AttributeKey<String> ServiceName = new AttributeKey<>("aws.smithy.kotlin#ServiceName");
    private static final AttributeKey<String> ClientName = new AttributeKey<>("aws.smithy.kotlin#ClientName");
    private static final AttributeKey<IdempotencyTokenProvider> IdempotencyTokenProvider = new AttributeKey<>("aws.smithy.kotlin#IdempotencyTokenProvider");
    private static final AttributeKey<LogMode> LogMode = new AttributeKey<>("aws.smithy.kotlin#LogMode");
    private static final AttributeKey<Boolean> EndpointDiscoveryEnabled = new AttributeKey<>("aws.smithy.kotlin#EndpointDiscoveryEnabled");

    private SdkClientOption() {
    }

    public static AttributeKey getClientName() {
        return ClientName;
    }

    public static AttributeKey getIdempotencyTokenProvider() {
        return IdempotencyTokenProvider;
    }

    public static AttributeKey getLogMode() {
        return LogMode;
    }

    public static AttributeKey getOperationName() {
        return OperationName;
    }

    public static AttributeKey getServiceName() {
        return ServiceName;
    }
}
