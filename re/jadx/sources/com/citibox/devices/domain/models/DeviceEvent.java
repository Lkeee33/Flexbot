package com.citibox.devices.domain.models;

import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0014\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0014\"#$%&'()*+,-./012345¨\u00066"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "B", "getRaw", "()B", "AccessDoorOpenError", "AccessDoorOpenSuccess", "CloseError", "CloseHitNotDetected", "CloseSlipDetected", "CloseSlipRemainingInside", "CloseTimeout", "DoorCloseSuccess", "DoorOpenError", "DoorOpenIncorrect", "DoorOpenStart", "DoorOpenSuccess", "FrameAccepted", "FrameRejected", "InvalidState", "LatchOutsideWhileOpening", "Null", "OpenDoorSlipDetected", "OpenMotionNotDetected", "Unknown", "Lcom/citibox/devices/domain/models/DeviceEvent$AccessDoorOpenError;", "Lcom/citibox/devices/domain/models/DeviceEvent$AccessDoorOpenSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent$CloseError;", "Lcom/citibox/devices/domain/models/DeviceEvent$CloseHitNotDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent$CloseSlipDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent$CloseSlipRemainingInside;", "Lcom/citibox/devices/domain/models/DeviceEvent$CloseTimeout;", "Lcom/citibox/devices/domain/models/DeviceEvent$DoorCloseSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenError;", "Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenIncorrect;", "Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenStart;", "Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent$FrameAccepted;", "Lcom/citibox/devices/domain/models/DeviceEvent$FrameRejected;", "Lcom/citibox/devices/domain/models/DeviceEvent$InvalidState;", "Lcom/citibox/devices/domain/models/DeviceEvent$LatchOutsideWhileOpening;", "Lcom/citibox/devices/domain/models/DeviceEvent$Null;", "Lcom/citibox/devices/domain/models/DeviceEvent$OpenDoorSlipDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent$OpenMotionNotDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent$Unknown;", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class DeviceEvent {
    public final byte raw;

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$AccessDoorOpenError;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AccessDoorOpenError extends DeviceEvent {
        public static final AccessDoorOpenError INSTANCE = new AccessDoorOpenError();

        private AccessDoorOpenError() {
            super((byte) 107, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$AccessDoorOpenSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AccessDoorOpenSuccess extends DeviceEvent {
        public static final AccessDoorOpenSuccess INSTANCE = new AccessDoorOpenSuccess();

        private AccessDoorOpenSuccess() {
            super((byte) 105, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$CloseError;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CloseError extends DeviceEvent {
        public static final CloseError INSTANCE = new CloseError();

        private CloseError() {
            super((byte) 15, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$CloseHitNotDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CloseHitNotDetected extends DeviceEvent {
        public static final CloseHitNotDetected INSTANCE = new CloseHitNotDetected();

        private CloseHitNotDetected() {
            super((byte) 12, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$CloseSlipDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CloseSlipDetected extends DeviceEvent {
        public static final CloseSlipDetected INSTANCE = new CloseSlipDetected();

        private CloseSlipDetected() {
            super((byte) 13, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$CloseSlipRemainingInside;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CloseSlipRemainingInside extends DeviceEvent {
        public static final CloseSlipRemainingInside INSTANCE = new CloseSlipRemainingInside();

        private CloseSlipRemainingInside() {
            super((byte) 11, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$CloseTimeout;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CloseTimeout extends DeviceEvent {
        public static final CloseTimeout INSTANCE = new CloseTimeout();

        private CloseTimeout() {
            super((byte) 14, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$DoorCloseSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DoorCloseSuccess extends DeviceEvent {
        public static final DoorCloseSuccess INSTANCE = new DoorCloseSuccess();

        private DoorCloseSuccess() {
            super((byte) 10, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenError;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DoorOpenError extends DeviceEvent {
        public static final DoorOpenError INSTANCE = new DoorOpenError();

        private DoorOpenError() {
            super((byte) 9, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenIncorrect;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DoorOpenIncorrect extends DeviceEvent {
        public static final DoorOpenIncorrect INSTANCE = new DoorOpenIncorrect();

        private DoorOpenIncorrect() {
            super((byte) 106, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenStart;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DoorOpenStart extends DeviceEvent {
        public static final DoorOpenStart INSTANCE = new DoorOpenStart();

        private DoorOpenStart() {
            super((byte) 4, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$DoorOpenSuccess;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DoorOpenSuccess extends DeviceEvent {
        public static final DoorOpenSuccess INSTANCE = new DoorOpenSuccess();

        private DoorOpenSuccess() {
            super((byte) 6, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$FrameAccepted;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FrameAccepted extends DeviceEvent {
        public static final FrameAccepted INSTANCE = new FrameAccepted();

        private FrameAccepted() {
            super((byte) 1, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$FrameRejected;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FrameRejected extends DeviceEvent {
        public static final FrameRejected INSTANCE = new FrameRejected();

        private FrameRejected() {
            super((byte) 2, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$InvalidState;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvalidState extends DeviceEvent {
        public static final InvalidState INSTANCE = new InvalidState();

        private InvalidState() {
            super((byte) 3, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$LatchOutsideWhileOpening;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LatchOutsideWhileOpening extends DeviceEvent {
        public static final LatchOutsideWhileOpening INSTANCE = new LatchOutsideWhileOpening();

        private LatchOutsideWhileOpening() {
            super((byte) 7, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$Null;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Null extends DeviceEvent {
        public static final Null INSTANCE = new Null();

        private Null() {
            super((byte) 0, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$OpenDoorSlipDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class OpenDoorSlipDetected extends DeviceEvent {
        public static final OpenDoorSlipDetected INSTANCE = new OpenDoorSlipDetected();

        private OpenDoorSlipDetected() {
            super((byte) 5, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$OpenMotionNotDetected;", "Lcom/citibox/devices/domain/models/DeviceEvent;", "()V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class OpenMotionNotDetected extends DeviceEvent {
        public static final OpenMotionNotDetected INSTANCE = new OpenMotionNotDetected();

        private OpenMotionNotDetected() {
            super((byte) 8, null);
        }
    }

    /* JADX INFO: compiled from: DeviceEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/citibox/devices/domain/models/DeviceEvent$Unknown;", "Lcom/citibox/devices/domain/models/DeviceEvent;", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "", "(B)V", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Unknown extends DeviceEvent {
        public Unknown(byte b2) {
            super(b2, null);
        }
    }

    public DeviceEvent(byte b2, DefaultConstructorMarker defaultConstructorMarker) {
        this.raw = b2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.citibox.devices.domain.models.DeviceEvent");
        return this.raw == ((DeviceEvent) other).raw;
    }

    public final byte getRaw() {
        return this.raw;
    }

    public int hashCode() {
        return this.raw;
    }
}
