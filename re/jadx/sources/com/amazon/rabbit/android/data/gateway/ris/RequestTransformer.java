package com.amazon.rabbit.android.data.gateway.ris;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* JADX INFO: compiled from: RequestTransformer.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/ris/RequestTransformer;", "", "<init>", "()V", "toBytes", "", "request", "Lokhttp3/Request;", "toMessage", "Lcom/amazon/rabbit/android/data/gateway/ris/RequestMessage;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequestTransformer {
    public static final int $stable = 0;
    private static final Gson GSON = new Gson();

    @Inject
    public RequestTransformer() {
    }

    private final RequestMessage toMessage(Request request) {
        return new RequestMessage(AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)"), request.url.url, request.method, request.headers.toMultimap(), request.body != null ? "{}" : null);
    }

    public final byte[] toBytes(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String json = GSON.toJson(toMessage(request));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = json.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }
}
