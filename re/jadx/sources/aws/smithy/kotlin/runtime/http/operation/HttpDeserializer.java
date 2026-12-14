package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.http.HttpCall;
import aws.smithy.kotlin.runtime.http.response.HttpResponse;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpSerde.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpDeserializer<T> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HttpSerde.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Laws/smithy/kotlin/runtime/http/operation/HttpDeserializer$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/http/operation/HttpDeserializer;", "Laws/smithy/kotlin/runtime/http/response/HttpResponse;", "Identity", "Laws/smithy/kotlin/runtime/http/operation/HttpDeserializer;", "getIdentity", "()Laws/smithy/kotlin/runtime/http/operation/HttpDeserializer;", "", "Unit", "getUnit", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final HttpDeserializer<HttpResponse> Identity = new NonStreaming<HttpResponse>() { // from class: aws.smithy.kotlin.runtime.http.operation.HttpDeserializer$Companion$Identity$1
            @Override // aws.smithy.kotlin.runtime.http.operation.HttpDeserializer.NonStreaming
            public final HttpResponse deserialize(ExecutionContext context, HttpCall call, byte[] bArr) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(call, "call");
                return call.response;
            }
        };
        private static final HttpDeserializer<Unit> Unit = new NonStreaming<Unit>() { // from class: aws.smithy.kotlin.runtime.http.operation.HttpDeserializer$Companion$Unit$1
            @Override // aws.smithy.kotlin.runtime.http.operation.HttpDeserializer.NonStreaming
            public final Unit deserialize(ExecutionContext context, HttpCall call, byte[] bArr) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(call, "call");
                return Unit.INSTANCE;
            }
        };

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HttpSerde.kt */
    public interface NonStreaming<T> extends HttpDeserializer<T> {
        T deserialize(ExecutionContext executionContext, HttpCall httpCall, byte[] bArr);
    }

    /* JADX INFO: compiled from: HttpSerde.kt */
    public interface Streaming<T> extends HttpDeserializer<T> {
        Object deserialize(ExecutionContext executionContext, HttpCall httpCall, Continuation<? super T> continuation);
    }
}
