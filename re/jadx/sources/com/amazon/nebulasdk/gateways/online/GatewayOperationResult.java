package com.amazon.nebulasdk.gateways.online;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatewayOperationResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;", "RESULT", "", "<init>", "()V", "apiUrl", "", "getApiUrl", "()Ljava/lang/String;", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error;", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Success;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GatewayOperationResult<RESULT> {

    /* JADX INFO: compiled from: GatewayOperationResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error;", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;", "", "<init>", "()V", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getException", "()Ljava/lang/Exception;", "GatewayError", "NetworkError", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error$GatewayError;", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error$NetworkError;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Error extends GatewayOperationResult {

        /* JADX INFO: compiled from: GatewayOperationResult.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error$GatewayError;", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error;", "apiUrl", "", "exception", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/gateway/GatewayException;)V", "getApiUrl", "()Ljava/lang/String;", "getException", "()Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GatewayError extends Error {
            private final String apiUrl;
            private final GatewayException exception;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GatewayError(String apiUrl, GatewayException exception) {
                super(null);
                Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.apiUrl = apiUrl;
                this.exception = exception;
            }

            public static /* synthetic */ GatewayError copy$default(GatewayError gatewayError, String str, GatewayException gatewayException, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = gatewayError.apiUrl;
                }
                if ((i2 & 2) != 0) {
                    gatewayException = gatewayError.exception;
                }
                return gatewayError.copy(str, gatewayException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getApiUrl() {
                return this.apiUrl;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final GatewayException getException() {
                return this.exception;
            }

            public final GatewayError copy(String apiUrl, GatewayException exception) {
                Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new GatewayError(apiUrl, exception);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GatewayError)) {
                    return false;
                }
                GatewayError gatewayError = (GatewayError) other;
                return Intrinsics.areEqual(this.apiUrl, gatewayError.apiUrl) && Intrinsics.areEqual(this.exception, gatewayError.exception);
            }

            @Override // com.amazon.nebulasdk.gateways.online.GatewayOperationResult
            public String getApiUrl() {
                return this.apiUrl;
            }

            @Override // com.amazon.nebulasdk.gateways.online.GatewayOperationResult.Error
            public GatewayException getException() {
                return this.exception;
            }

            public int hashCode() {
                return this.exception.hashCode() + (this.apiUrl.hashCode() * 31);
            }

            public String toString() {
                return "GatewayError(apiUrl=" + this.apiUrl + ", exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: GatewayOperationResult.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error$NetworkError;", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Error;", "apiUrl", "", "exception", "Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;)V", "getApiUrl", "()Ljava/lang/String;", "getException", "()Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class NetworkError extends Error {
            private final String apiUrl;
            private final NetworkFailureException exception;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NetworkError(String apiUrl, NetworkFailureException exception) {
                super(null);
                Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.apiUrl = apiUrl;
                this.exception = exception;
            }

            public static /* synthetic */ NetworkError copy$default(NetworkError networkError, String str, NetworkFailureException networkFailureException, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = networkError.apiUrl;
                }
                if ((i2 & 2) != 0) {
                    networkFailureException = networkError.exception;
                }
                return networkError.copy(str, networkFailureException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getApiUrl() {
                return this.apiUrl;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final NetworkFailureException getException() {
                return this.exception;
            }

            public final NetworkError copy(String apiUrl, NetworkFailureException exception) {
                Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
                Intrinsics.checkNotNullParameter(exception, "exception");
                return new NetworkError(apiUrl, exception);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NetworkError)) {
                    return false;
                }
                NetworkError networkError = (NetworkError) other;
                return Intrinsics.areEqual(this.apiUrl, networkError.apiUrl) && Intrinsics.areEqual(this.exception, networkError.exception);
            }

            @Override // com.amazon.nebulasdk.gateways.online.GatewayOperationResult
            public String getApiUrl() {
                return this.apiUrl;
            }

            @Override // com.amazon.nebulasdk.gateways.online.GatewayOperationResult.Error
            public NetworkFailureException getException() {
                return this.exception;
            }

            public int hashCode() {
                return this.exception.hashCode() + (this.apiUrl.hashCode() * 31);
            }

            public String toString() {
                return "NetworkError(apiUrl=" + this.apiUrl + ", exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        private Error() {
            super(null);
        }

        public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Exception getException();
    }

    /* JADX INFO: compiled from: GatewayOperationResult.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000e\u0010\u000f\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\fJ(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Success;", "RESULT", "", "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;", "apiUrl", "", "output", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getApiUrl", "()Ljava/lang/String;", "getOutput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult$Success;", "equals", "", "other", "hashCode", "", "toString", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success<RESULT> extends GatewayOperationResult<RESULT> {
        private final String apiUrl;
        private final RESULT output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String apiUrl, RESULT output) {
            super(null);
            Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
            Intrinsics.checkNotNullParameter(output, "output");
            this.apiUrl = apiUrl;
            this.output = output;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, String str, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                str = success.apiUrl;
            }
            if ((i2 & 2) != 0) {
                obj = success.output;
            }
            return success.copy(str, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApiUrl() {
            return this.apiUrl;
        }

        public final RESULT component2() {
            return this.output;
        }

        public final Success<RESULT> copy(String apiUrl, RESULT output) {
            Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
            Intrinsics.checkNotNullParameter(output, "output");
            return new Success<>(apiUrl, output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.apiUrl, success.apiUrl) && Intrinsics.areEqual(this.output, success.output);
        }

        @Override // com.amazon.nebulasdk.gateways.online.GatewayOperationResult
        public String getApiUrl() {
            return this.apiUrl;
        }

        public final RESULT getOutput() {
            return this.output;
        }

        public int hashCode() {
            return this.output.hashCode() + (this.apiUrl.hashCode() * 31);
        }

        public String toString() {
            return "Success(apiUrl=" + this.apiUrl + ", output=" + this.output + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private GatewayOperationResult() {
    }

    public /* synthetic */ GatewayOperationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getApiUrl();
}
