package com.amazon.flex.rabbit.sentinel.sentinelBuilder;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SentinelEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "", "<init>", "()V", "CameraError", "SDKError", "AutoSelfieError", "FaceDetectorError", "GooglePlayServicesError", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$AutoSelfieError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$CameraError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$FaceDetectorError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$GooglePlayServicesError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$SDKError;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SentinelException extends Throwable {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$AutoSelfieError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AutoSelfieError extends SentinelException {
        public static final AutoSelfieError INSTANCE = new AutoSelfieError();
        public static final int $stable = 8;

        private AutoSelfieError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$CameraError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CameraError extends SentinelException {
        public static final CameraError INSTANCE = new CameraError();
        public static final int $stable = 8;

        private CameraError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$FaceDetectorError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FaceDetectorError extends SentinelException {
        public static final FaceDetectorError INSTANCE = new FaceDetectorError();
        public static final int $stable = 8;

        private FaceDetectorError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$GooglePlayServicesError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GooglePlayServicesError extends SentinelException {
        public static final GooglePlayServicesError INSTANCE = new GooglePlayServicesError();
        public static final int $stable = 8;

        private GooglePlayServicesError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException$SDKError;", "Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelException;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SDKError extends SentinelException {
        public static final SDKError INSTANCE = new SDKError();
        public static final int $stable = 8;

        private SDKError() {
            super(null);
        }
    }

    private SentinelException() {
    }

    public /* synthetic */ SentinelException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
