package com.citibox.devices.data.model;

import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselVideoHelperKt;
import com.citibox.devices.domain.models.DeviceEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFrame.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/citibox/devices/data/model/DeviceFrame;", "", "()V", "Encrypted", "Event", "Unknown", "Lcom/citibox/devices/data/model/DeviceFrame$Encrypted;", "Lcom/citibox/devices/data/model/DeviceFrame$Event;", "Lcom/citibox/devices/data/model/DeviceFrame$Unknown;", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class DeviceFrame {

    /* JADX INFO: compiled from: DeviceFrame.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/devices/data/model/DeviceFrame$Encrypted;", "Lcom/citibox/devices/data/model/DeviceFrame;", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "", "([B)V", "getRaw", "()[B", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Encrypted extends DeviceFrame {
        public final byte[] raw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Encrypted(byte[] raw) {
            super(null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            this.raw = raw;
        }

        public final byte[] getRaw() {
            return this.raw;
        }
    }

    /* JADX INFO: compiled from: DeviceFrame.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/devices/data/model/DeviceFrame$Event;", "Lcom/citibox/devices/data/model/DeviceFrame;", "deviceEvent", "Lcom/citibox/devices/domain/models/DeviceEvent;", "(Lcom/citibox/devices/domain/models/DeviceEvent;)V", "getDeviceEvent", "()Lcom/citibox/devices/domain/models/DeviceEvent;", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Event extends DeviceFrame {
        public final DeviceEvent deviceEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(DeviceEvent deviceEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(deviceEvent, "deviceEvent");
            this.deviceEvent = deviceEvent;
        }

        public final DeviceEvent getDeviceEvent() {
            return this.deviceEvent;
        }
    }

    /* JADX INFO: compiled from: DeviceFrame.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/citibox/devices/data/model/DeviceFrame$Unknown;", "Lcom/citibox/devices/data/model/DeviceFrame;", ViewGuidanceCarouselVideoHelperKt.RESOURCE_DEF_TYPE_RAW, "", "([B)V", "getRaw", "()[B", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Unknown extends DeviceFrame {
        public final byte[] raw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(byte[] raw) {
            super(null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            this.raw = raw;
        }

        public final byte[] getRaw() {
            return this.raw;
        }
    }

    private DeviceFrame() {
    }

    public /* synthetic */ DeviceFrame(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
