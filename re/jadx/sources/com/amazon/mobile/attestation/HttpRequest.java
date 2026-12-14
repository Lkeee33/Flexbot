package com.amazon.mobile.attestation;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.http.security.HttpMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationHttpInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\r\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/HttpRequest;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/http/security/HttpMessage;", "delegate", "()Ljava/lang/Object;", "builder", "Lcom/amazon/mobile/attestation/HttpRequestBuilder;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HttpRequest<T> extends HttpMessage {

    /* JADX INFO: compiled from: AttestationHttpInterceptor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        public static <T> String targetUri(HttpRequest<T> httpRequest) {
            return HttpMessage.DefaultImpls.targetUri(httpRequest);
        }
    }

    HttpRequestBuilder<T> builder();

    T delegate();
}
