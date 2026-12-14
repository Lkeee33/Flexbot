package com.amazon.http.security;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: HttpMessageSigner.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/http/security/HttpMessage;", "", "authority", "", "headers", "", "", "method", RabbitGeoStudioLaunchContext.PARAM_PATH, "query", "scheme", "targetUri", "HttpMessageSignature"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface HttpMessage {

    /* JADX INFO: compiled from: HttpMessageSigner.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String targetUri(HttpMessage httpMessage) {
            throw new SignatureException(SignatureError.SIGNATURE_PARAMETERS_UNSUPPORTED_COMPONENT, "@target-uri not supported");
        }
    }

    String authority();

    Map<String, List<String>> headers();

    String method();

    String path();

    String query();

    String scheme();

    String targetUri();
}
