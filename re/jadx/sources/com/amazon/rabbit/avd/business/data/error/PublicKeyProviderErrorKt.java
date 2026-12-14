package com.amazon.rabbit.avd.business.data.error;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyProviderError.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"errorType", "", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "getErrorType", "(Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;)Ljava/lang/String;", "RabbitAVDAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PublicKeyProviderErrorKt {
    public static final String getErrorType(PublicKeyProviderError publicKeyProviderError) {
        Intrinsics.checkNotNullParameter(publicKeyProviderError, "<this>");
        if (publicKeyProviderError instanceof PublicKeyProviderError.UrlNotSetError) {
            return "UrlNotSetError";
        }
        if (!(publicKeyProviderError instanceof PublicKeyProviderError.NetworkError)) {
            if (publicKeyProviderError instanceof PublicKeyProviderError.JsonParsingError) {
                return "JsonParsingError";
            }
            if (publicKeyProviderError instanceof PublicKeyProviderError.UnexpectedError) {
                return "UnexpectedError";
            }
            throw new NoWhenBranchMatchedException();
        }
        PublicKeyProviderError.NetworkError networkError = (PublicKeyProviderError.NetworkError) publicKeyProviderError;
        if (networkError instanceof PublicKeyProviderError.NetworkError.UnknownHostError) {
            return "UnknownHostError";
        }
        if (networkError instanceof PublicKeyProviderError.NetworkError.TimeoutError) {
            return "TimeoutError";
        }
        if (networkError instanceof PublicKeyProviderError.NetworkError.ConnectionError) {
            return "ConnectionError";
        }
        if (networkError instanceof PublicKeyProviderError.NetworkError.HttpError) {
            return "HttpError";
        }
        throw new NoWhenBranchMatchedException();
    }
}
