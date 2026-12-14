package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes21.dex */
public final class HttpException extends RuntimeException {
    public HttpException(Response<?> response) {
        super(getMessage(response));
        okhttp3.Response response2 = response.rawResponse;
        int i2 = response2.code;
        String str = response2.message;
    }

    private static String getMessage(Response<?> response) {
        Objects.requireNonNull(response, "response == null");
        StringBuilder sb = new StringBuilder("HTTP ");
        okhttp3.Response response2 = response.rawResponse;
        sb.append(response2.code);
        sb.append(" ");
        sb.append(response2.message);
        return sb.toString();
    }
}
