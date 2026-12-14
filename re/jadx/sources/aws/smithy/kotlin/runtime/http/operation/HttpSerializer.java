package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.http.request.HttpRequestBuilder;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpSerde.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HttpSerializer<T> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: HttpSerde.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Laws/smithy/kotlin/runtime/http/operation/HttpSerializer$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/http/operation/HttpSerializer;", "", "Unit", "Laws/smithy/kotlin/runtime/http/operation/HttpSerializer;", "getUnit", "()Laws/smithy/kotlin/runtime/http/operation/HttpSerializer;", "http-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final HttpSerializer<Unit> Unit = new NonStreaming<Unit>() { // from class: aws.smithy.kotlin.runtime.http.operation.HttpSerializer$Companion$Unit$1
            @Override // aws.smithy.kotlin.runtime.http.operation.HttpSerializer.NonStreaming
            public final HttpRequestBuilder serialize(ExecutionContext context, Unit unit) {
                Unit input = unit;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(input, "input");
                return new HttpRequestBuilder();
            }
        };

        private Companion() {
        }

        public static HttpSerializer getUnit() {
            return Unit;
        }
    }

    /* JADX INFO: compiled from: HttpSerde.kt */
    public interface NonStreaming<T> extends HttpSerializer<T> {
        HttpRequestBuilder serialize(ExecutionContext executionContext, T t2);
    }

    /* JADX INFO: compiled from: HttpSerde.kt */
    public interface Streaming<T> extends HttpSerializer<T> {
        Object serialize();
    }
}
