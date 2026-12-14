package com.amazon.camel.droid.communication.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes23.dex */
public class ConnectionStatus {
    public static final ConnectionStatus CONNECTED = new ConnectionStatus("CONNECTED", 0);
    public static final ConnectionStatus DISCONNECTED = new AnonymousClass1();
    private static final /* synthetic */ ConnectionStatus[] $VALUES = $values();

    /* JADX INFO: renamed from: com.amazon.camel.droid.communication.model.ConnectionStatus$1, reason: invalid class name */
    public final enum AnonymousClass1 extends ConnectionStatus {
        private ConnectErrorCode reason;

        public /* synthetic */ AnonymousClass1() {
            this("DISCONNECTED", 1);
        }

        private AnonymousClass1(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.camel.droid.communication.model.ConnectionStatus
        public ConnectErrorCode getReason() {
            return this.reason;
        }

        @Override // com.amazon.camel.droid.communication.model.ConnectionStatus
        public ConnectionStatus setReason(ConnectErrorCode connectErrorCode) {
            this.reason = connectErrorCode;
            return this;
        }
    }

    private static /* synthetic */ ConnectionStatus[] $values() {
        return new ConnectionStatus[]{CONNECTED, DISCONNECTED};
    }

    private ConnectionStatus(String str, int i2) {
        super(str, i2);
    }

    public /* synthetic */ ConnectionStatus(String str, int i2, int i3) {
        this(str, i2);
    }

    public static ConnectionStatus valueOf(String str) {
        return (ConnectionStatus) Enum.valueOf(ConnectionStatus.class, str);
    }

    public static ConnectionStatus[] values() {
        return (ConnectionStatus[]) $VALUES.clone();
    }

    public ConnectErrorCode getReason() {
        throw new RuntimeException("Invalid operation.");
    }

    public ConnectionStatus setReason(ConnectErrorCode connectErrorCode) {
        throw new RuntimeException("Invalid operation.");
    }
}
