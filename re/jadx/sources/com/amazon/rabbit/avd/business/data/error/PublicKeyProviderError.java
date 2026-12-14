package com.amazon.rabbit.avd.business.data.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyProviderError.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\t\n\u000b\fB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "UrlNotSetError", "NetworkError", "JsonParsingError", "UnexpectedError", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$JsonParsingError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$UnexpectedError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$UrlNotSetError;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PublicKeyProviderError extends Exception {

    /* JADX INFO: compiled from: PublicKeyProviderError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$JsonParsingError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class JsonParsingError extends PublicKeyProviderError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsonParsingError(Throwable cause) {
            super("Failed to parse the server response.", cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: PublicKeyProviderError.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "UnknownHostError", "TimeoutError", "ConnectionError", "HttpError", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$ConnectionError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$HttpError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$TimeoutError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$UnknownHostError;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class NetworkError extends PublicKeyProviderError {

        /* JADX INFO: compiled from: PublicKeyProviderError.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$ConnectionError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ConnectionError extends NetworkError {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ConnectionError(Throwable cause) {
                super("Network error: Failed to connect to the server. Please check your internet connection.", cause, null);
                Intrinsics.checkNotNullParameter(cause, "cause");
            }
        }

        /* JADX INFO: compiled from: PublicKeyProviderError.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$HttpError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "statusCode", "", "statusMessage", "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class HttpError extends NetworkError {
            private final int statusCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public HttpError(int i2, String statusMessage) {
                super("HTTP error: " + i2 + " " + statusMessage, null, 2, 0 == true ? 1 : 0);
                Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
                this.statusCode = i2;
            }

            public final int getStatusCode() {
                return this.statusCode;
            }
        }

        /* JADX INFO: compiled from: PublicKeyProviderError.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$TimeoutError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TimeoutError extends NetworkError {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TimeoutError(Throwable cause) {
                super("Network error: Connection timed out. The server is taking too long to respond.", cause, null);
                Intrinsics.checkNotNullParameter(cause, "cause");
            }
        }

        /* JADX INFO: compiled from: PublicKeyProviderError.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError$UnknownHostError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$NetworkError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UnknownHostError extends NetworkError {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnknownHostError(Throwable cause) {
                super("Network error: Unable to reach the server. Please check your internet connection.", cause, null);
                Intrinsics.checkNotNullParameter(cause, "cause");
            }
        }

        private NetworkError(String str, Throwable th) {
            super(str, th, null);
        }

        public /* synthetic */ NetworkError(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th, null);
        }

        public /* synthetic */ NetworkError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, th);
        }
    }

    /* JADX INFO: compiled from: PublicKeyProviderError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$UnexpectedError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UnexpectedError extends PublicKeyProviderError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnexpectedError(Throwable cause) {
            super("An unexpected error occurred while fetching the public key.", cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: PublicKeyProviderError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError$UrlNotSetError;", "Lcom/amazon/rabbit/avd/business/data/error/PublicKeyProviderError;", "<init>", "()V", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UrlNotSetError extends PublicKeyProviderError {
        /* JADX WARN: Multi-variable type inference failed */
        public UrlNotSetError() {
            super("URL not set. Call setUrl() first.", null, 2, 0 == true ? 1 : 0);
        }
    }

    private PublicKeyProviderError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ PublicKeyProviderError(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th, null);
    }

    public /* synthetic */ PublicKeyProviderError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }
}
