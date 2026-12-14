package retrofit2;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes21.dex */
public final class Response<T> {
    public final T body;
    public final ResponseBody errorBody;
    public final okhttp3.Response rawResponse;

    public Response(okhttp3.Response response, T t2, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = t2;
        this.errorBody = responseBody;
    }

    public static <T> Response<T> error(int i2, ResponseBody responseBody) {
        Objects.requireNonNull(responseBody, "body == null");
        if (i2 < 400) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "code < 400: "));
        }
        okhttp3.Response.Builder builder = new okhttp3.Response.Builder();
        builder.body = new OkHttpCall.NoContentResponseBody(responseBody.contentType(), responseBody.contentLength());
        builder.code = i2;
        Intrinsics.checkNotNullParameter("Response.error()", "message");
        builder.message = "Response.error()";
        builder.protocol(Protocol.HTTP_1_1);
        Request.Builder builder2 = new Request.Builder();
        builder2.url("http://localhost/");
        Request request = builder2.build();
        Intrinsics.checkNotNullParameter(request, "request");
        builder.request = request;
        return error(responseBody, builder.build());
    }

    public static <T> Response<T> error(ResponseBody responseBody, okhttp3.Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new Response<>(response, null, responseBody);
    }

    public static <T> Response<T> success(int i2, T t2) {
        if (i2 < 200 || i2 >= 300) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "code < 200 or >= 300: "));
        }
        okhttp3.Response.Builder builder = new okhttp3.Response.Builder();
        builder.code = i2;
        Intrinsics.checkNotNullParameter("Response.success()", "message");
        builder.message = "Response.success()";
        builder.protocol(Protocol.HTTP_1_1);
        Request.Builder builder2 = new Request.Builder();
        builder2.url("http://localhost/");
        Request request = builder2.build();
        Intrinsics.checkNotNullParameter(request, "request");
        builder.request = request;
        return success(t2, builder.build());
    }

    public static <T> Response<T> success(T t2) {
        okhttp3.Response.Builder builder = new okhttp3.Response.Builder();
        builder.code = 200;
        Intrinsics.checkNotNullParameter("OK", "message");
        builder.message = "OK";
        builder.protocol(Protocol.HTTP_1_1);
        Request.Builder builder2 = new Request.Builder();
        builder2.url("http://localhost/");
        Request request = builder2.build();
        Intrinsics.checkNotNullParameter(request, "request");
        builder.request = request;
        return success(t2, builder.build());
    }

    public static <T> Response<T> success(T t2, Headers headers) {
        Objects.requireNonNull(headers, "headers == null");
        okhttp3.Response.Builder builder = new okhttp3.Response.Builder();
        builder.code = 200;
        Intrinsics.checkNotNullParameter("OK", "message");
        builder.message = "OK";
        builder.protocol(Protocol.HTTP_1_1);
        builder.headers(headers);
        Request.Builder builder2 = new Request.Builder();
        builder2.url("http://localhost/");
        Request request = builder2.build();
        Intrinsics.checkNotNullParameter(request, "request");
        builder.request = request;
        return success(t2, builder.build());
    }

    public static <T> Response<T> success(T t2, okhttp3.Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new Response<>(response, t2, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public final String toString() {
        return this.rawResponse.toString();
    }
}
