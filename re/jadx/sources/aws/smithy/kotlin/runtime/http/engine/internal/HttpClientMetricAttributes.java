package aws.smithy.kotlin.runtime.http.engine.internal;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: HttpClientMetrics.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Laws/smithy/kotlin/runtime/http/engine/internal/HttpClientMetricAttributes;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/collections/Attributes;", "IdleConnection", "Laws/smithy/kotlin/runtime/collections/Attributes;", "getIdleConnection", "()Laws/smithy/kotlin/runtime/collections/Attributes;", "AcquiredConnection", "getAcquiredConnection", "QueuedRequest", "getQueuedRequest", "InFlightRequest", "getInFlightRequest", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HttpClientMetricAttributes {
    private static final Attributes AcquiredConnection;
    public static final HttpClientMetricAttributes INSTANCE = new HttpClientMetricAttributes();
    private static final Attributes IdleConnection;
    private static final Attributes InFlightRequest;
    private static final Attributes QueuedRequest;

    static {
        AttributesBuilder attributesBuilder = new AttributesBuilder();
        attributesBuilder.to("state", "idle");
        IdleConnection = attributesBuilder.attributes;
        AttributesBuilder attributesBuilder2 = new AttributesBuilder();
        attributesBuilder2.to("state", "acquired");
        AcquiredConnection = attributesBuilder2.attributes;
        AttributesBuilder attributesBuilder3 = new AttributesBuilder();
        attributesBuilder3.to("state", "queued");
        QueuedRequest = attributesBuilder3.attributes;
        AttributesBuilder attributesBuilder4 = new AttributesBuilder();
        attributesBuilder4.to("state", "in-flight");
        InFlightRequest = attributesBuilder4.attributes;
    }

    private HttpClientMetricAttributes() {
    }

    public static Attributes getAcquiredConnection() {
        return AcquiredConnection;
    }

    public static Attributes getIdleConnection() {
        return IdleConnection;
    }

    public static Attributes getInFlightRequest() {
        return InFlightRequest;
    }

    public static Attributes getQueuedRequest() {
        return QueuedRequest;
    }
}
