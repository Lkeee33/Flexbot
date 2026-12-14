package com.amazon.camel.droid.transportmanager.status;

import com.amazon.camel.droid.communication.model.ConnectErrorCode;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes23.dex */
public class DeviceStatus {
    public static final DeviceStatus CONNECTED = new DeviceStatus("CONNECTED", 0);
    public static final DeviceStatus DISCONNECTED = new AnonymousClass1();
    private static final /* synthetic */ DeviceStatus[] $VALUES = $values();

    /* JADX INFO: renamed from: com.amazon.camel.droid.transportmanager.status.DeviceStatus$1, reason: invalid class name */
    public final enum AnonymousClass1 extends DeviceStatus {
        private ConnectErrorCode reason;

        public /* synthetic */ AnonymousClass1() {
            this("DISCONNECTED", 1);
        }

        private AnonymousClass1(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.camel.droid.transportmanager.status.DeviceStatus
        public ConnectErrorCode getReason() {
            return this.reason;
        }

        @Override // com.amazon.camel.droid.transportmanager.status.DeviceStatus
        public DeviceStatus setReason(ConnectErrorCode connectErrorCode) {
            this.reason = connectErrorCode;
            return this;
        }
    }

    private static /* synthetic */ DeviceStatus[] $values() {
        return new DeviceStatus[]{CONNECTED, DISCONNECTED};
    }

    private DeviceStatus(String str, int i2) {
        super(str, i2);
    }

    public /* synthetic */ DeviceStatus(String str, int i2, int i3) {
        this(str, i2);
    }

    public static DeviceStatus valueOf(String str) {
        return (DeviceStatus) Enum.valueOf(DeviceStatus.class, str);
    }

    public static DeviceStatus[] values() {
        return (DeviceStatus[]) $VALUES.clone();
    }

    public ConnectErrorCode getReason() {
        throw new RuntimeException("Invalid operation.");
    }

    public DeviceStatus setReason(ConnectErrorCode connectErrorCode) {
        throw new RuntimeException("Invalid operation.");
    }
}
