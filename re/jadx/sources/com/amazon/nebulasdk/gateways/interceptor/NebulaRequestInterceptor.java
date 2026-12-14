package com.amazon.nebulasdk.gateways.interceptor;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: NebulaRequestInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor;", "", "onRequestFinished", "", "apiUrl", "", "request", "result", "Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult;", "RequestResult", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NebulaRequestInterceptor {

    /* JADX INFO: compiled from: NebulaRequestInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult;", "", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult$Error;", "Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult$Success;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface RequestResult {

        /* JADX INFO: compiled from: NebulaRequestInterceptor.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult$Error;", "Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Error implements RequestResult {
            private final Exception exception;

            public Error(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.exception = exception;
            }

            public static /* synthetic */ Error copy$default(Error error, Exception exc, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    exc = error.exception;
                }
                return error.copy(exc);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Exception getException() {
                return this.exception;
            }

            public final Error copy(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new Error(exception);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.exception, ((Error) other).exception);
            }

            public final Exception getException() {
                return this.exception;
            }

            public int hashCode() {
                return this.exception.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: NebulaRequestInterceptor.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult$Success;", "Lcom/amazon/nebulasdk/gateways/interceptor/NebulaRequestInterceptor$RequestResult;", "response", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "Lorg/json/JSONObject;", "<init>", "(Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;)V", "getResponse", "()Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Success implements RequestResult {
            private final HTTPResponse<?, JSONObject> response;

            public Success(HTTPResponse<?, JSONObject> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.response = response;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, HTTPResponse hTTPResponse, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    hTTPResponse = success.response;
                }
                return success.copy(hTTPResponse);
            }

            public final HTTPResponse<?, JSONObject> component1() {
                return this.response;
            }

            public final Success copy(HTTPResponse<?, JSONObject> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return new Success(response);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
            }

            public final HTTPResponse<?, JSONObject> getResponse() {
                return this.response;
            }

            public int hashCode() {
                return this.response.hashCode();
            }

            public String toString() {
                return "Success(response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }
    }

    void onRequestFinished(String apiUrl, Object request, RequestResult result);
}
