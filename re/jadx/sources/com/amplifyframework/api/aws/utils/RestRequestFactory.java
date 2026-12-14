package com.amplifyframework.api.aws.utils;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.api.rest.HttpMethod;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes18.dex */
public final class RestRequestFactory {

    /* JADX INFO: renamed from: com.amplifyframework.api.aws.utils.RestRequestFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amplifyframework$api$rest$HttpMethod;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            $SwitchMap$com$amplifyframework$api$rest$HttpMethod = iArr;
            try {
                iArr[HttpMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amplifyframework$api$rest$HttpMethod[HttpMethod.PUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amplifyframework$api$rest$HttpMethod[HttpMethod.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amplifyframework$api$rest$HttpMethod[HttpMethod.HEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amplifyframework$api$rest$HttpMethod[HttpMethod.PATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amplifyframework$api$rest$HttpMethod[HttpMethod.DELETE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public interface BodyCreationStrategy {
        void buildRequest(Request.Builder builder, byte[] bArr);
    }

    private RestRequestFactory() {
    }

    @NonNull
    public static Request createRequest(@NonNull URL url, @Nullable byte[] bArr, @Nullable Map<String, String> map, @NonNull HttpMethod httpMethod) throws EOFException {
        Objects.requireNonNull(url);
        Objects.requireNonNull(httpMethod);
        Request.Builder builder = new Request.Builder();
        builder.url(url);
        switch (AnonymousClass1.$SwitchMap$com$amplifyframework$api$rest$HttpMethod[httpMethod.ordinal()]) {
            case 1:
                builder.get();
                break;
            case 2:
                populateBody(builder, bArr, new RestRequestFactory$$ExternalSyntheticLambda0());
                break;
            case 3:
                populateBody(builder, bArr, new RestRequestFactory$$ExternalSyntheticLambda1());
                break;
            case 4:
                builder.head();
                break;
            case 5:
                populateBody(builder, bArr, new RestRequestFactory$$ExternalSyntheticLambda2());
                break;
            case 6:
                if (bArr == null) {
                    Request.Builder.delete$default(builder, null, 1, null);
                } else {
                    populateBody(builder, bArr, new RestRequestFactory$$ExternalSyntheticLambda3());
                }
                break;
        }
        if (map != null) {
            builder.headers(Headers.of(map));
        }
        return builder.build();
    }

    @NonNull
    public static URL createURL(@NonNull String str, @Nullable String str2, @Nullable Map<String, String> map) throws MalformedURLException, EOFException {
        URL url = new URL(str);
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.scheme(url.getProtocol());
        builder.host(url.getHost());
        String pathSegment = stripLeadingSlashes(url.getPath());
        Intrinsics.checkNotNullParameter(pathSegment, "pathSegment");
        builder.push(0, pathSegment, pathSegment.length(), false, false);
        if (url.getPort() != -1) {
            builder.port(url.getPort());
        }
        if (str2 != null) {
            builder.addPathSegments(stripLeadingSlashes(str2));
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.addQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        try {
            return new URL(Uri.decode(builder.build().url().toString()));
        } catch (MalformedURLException e2) {
            throw new MalformedURLException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createRequest$0(Request.Builder builder, byte[] bArr) {
        builder.put(RequestBody.create(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createRequest$1(Request.Builder builder, byte[] bArr) {
        builder.post(RequestBody.create(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createRequest$2(Request.Builder builder, byte[] bArr) {
        builder.patch(RequestBody.create(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$createRequest$3(Request.Builder builder, byte[] bArr) {
        builder.method("DELETE", RequestBody.create(bArr));
    }

    private static void populateBody(Request.Builder builder, byte[] bArr, BodyCreationStrategy bodyCreationStrategy) {
        if (bArr != null) {
            bodyCreationStrategy.buildRequest(builder, bArr);
        }
    }

    private static String stripLeadingSlashes(String str) {
        return str.replaceAll("^[\\\\/]+", "");
    }
}
