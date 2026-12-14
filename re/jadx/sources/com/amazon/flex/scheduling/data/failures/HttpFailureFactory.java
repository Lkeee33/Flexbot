package com.amazon.flex.scheduling.data.failures;

import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpFailureFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u00028\u00002\u0010\u0010\b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/failures/HttpFailureFactory;", "FailureType", "", "handleHttpCode", EzetapConstants.CODE, "", "(I)Ljava/lang/Object;", "handleHttpErrorResponse", "response", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "Lorg/json/JSONObject;", "(Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;)Ljava/lang/Object;", "handleException", "throwable", "", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HttpFailureFactory<FailureType> {

    /* JADX INFO: compiled from: HttpFailureFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <FailureType> FailureType handleHttpErrorResponse(HttpFailureFactory<FailureType> httpFailureFactory, HTTPResponse<?, JSONObject> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return (FailureType) HttpFailureFactory.super.handleHttpErrorResponse(response);
        }
    }

    FailureType handleException(Throwable throwable);

    FailureType handleHttpCode(int code);

    default FailureType handleHttpErrorResponse(HTTPResponse<?, JSONObject> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return handleHttpCode(response.getStatusCode());
    }
}
