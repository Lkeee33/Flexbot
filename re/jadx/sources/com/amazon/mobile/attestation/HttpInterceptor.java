package com.amazon.mobile.attestation;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationHttpInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH&¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/HttpInterceptor;", "", "processRequest", ExifInterface.GPS_DIRECTION_TRUE, "request", "Lcom/amazon/mobile/attestation/HttpRequest;", ExtendedNewsfeedRow.BODY, "", "(Lcom/amazon/mobile/attestation/HttpRequest;[B)Ljava/lang/Object;", "processResponse", "response", "Lcom/amazon/mobile/attestation/HttpResponse;", "(Lcom/amazon/mobile/attestation/HttpResponse;)Ljava/lang/Object;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HttpInterceptor {
    <T> T processRequest(HttpRequest<T> request, byte[] body) throws AttestationException;

    <T> T processResponse(HttpResponse<T> response) throws AttestationException;
}
