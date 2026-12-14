package com.citibox.devices.domain.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OpenException.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\r\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\r\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !¨\u0006\""}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "ClosingHitNotDetected", "ClosingSlipNotDetected", "ClosingTimeout", "ErrorFrame", "InvalidAction", "InvalidFrame", "LatchOutsideWhileOpening", "MaxAttempts", "OpenMotionNotDetected", "SeveralLocksWithSharedDataMatrix", "SlipRemainingInside", "Unknown", "UnknownErrorWhileOpening", "Lcom/citibox/devices/domain/exceptions/OpenException$ClosingHitNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException$ClosingSlipNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException$ClosingTimeout;", "Lcom/citibox/devices/domain/exceptions/OpenException$ErrorFrame;", "Lcom/citibox/devices/domain/exceptions/OpenException$InvalidAction;", "Lcom/citibox/devices/domain/exceptions/OpenException$InvalidFrame;", "Lcom/citibox/devices/domain/exceptions/OpenException$LatchOutsideWhileOpening;", "Lcom/citibox/devices/domain/exceptions/OpenException$MaxAttempts;", "Lcom/citibox/devices/domain/exceptions/OpenException$OpenMotionNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException$SeveralLocksWithSharedDataMatrix;", "Lcom/citibox/devices/domain/exceptions/OpenException$SlipRemainingInside;", "Lcom/citibox/devices/domain/exceptions/OpenException$Unknown;", "Lcom/citibox/devices/domain/exceptions/OpenException$UnknownErrorWhileOpening;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class OpenException extends RuntimeException {
    public final String message;

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$ClosingHitNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ClosingHitNotDetected extends OpenException {
        public ClosingHitNotDetected(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$ClosingSlipNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ClosingSlipNotDetected extends OpenException {
        public ClosingSlipNotDetected(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$ClosingTimeout;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ClosingTimeout extends OpenException {
        public ClosingTimeout(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$ErrorFrame;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ErrorFrame extends OpenException {
        public ErrorFrame(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$InvalidAction;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvalidAction extends OpenException {
        public InvalidAction(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$InvalidFrame;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvalidFrame extends OpenException {
        public InvalidFrame(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$LatchOutsideWhileOpening;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LatchOutsideWhileOpening extends OpenException {
        public LatchOutsideWhileOpening(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$MaxAttempts;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MaxAttempts extends OpenException {
        public MaxAttempts(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$OpenMotionNotDetected;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class OpenMotionNotDetected extends OpenException {
        public OpenMotionNotDetected(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$SeveralLocksWithSharedDataMatrix;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class SeveralLocksWithSharedDataMatrix extends OpenException {
        public SeveralLocksWithSharedDataMatrix(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$SlipRemainingInside;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class SlipRemainingInside extends OpenException {
        public SlipRemainingInside(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$Unknown;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Unknown extends OpenException {
        public Unknown(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: compiled from: OpenException.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/exceptions/OpenException$UnknownErrorWhileOpening;", "Lcom/citibox/devices/domain/exceptions/OpenException;", "message", "", "(Ljava/lang/String;)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class UnknownErrorWhileOpening extends OpenException {
        public UnknownErrorWhileOpening(String str) {
            super(str, null);
        }
    }

    public OpenException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super(str);
        this.message = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
