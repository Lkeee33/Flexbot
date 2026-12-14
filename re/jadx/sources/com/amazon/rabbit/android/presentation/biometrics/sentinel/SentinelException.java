package com.amazon.rabbit.android.presentation.biometrics.sentinel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SentinelEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException;", "", "<init>", "()V", "CameraError", "SDKError", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException$CameraError;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException$SDKError;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SentinelException extends Throwable {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException$CameraError;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CameraError extends SentinelException {
        public static final CameraError INSTANCE = new CameraError();
        public static final int $stable = 8;

        private CameraError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException$SDKError;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelException;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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
