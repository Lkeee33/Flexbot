package com.amazon.accesspoint.security.status;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes22.dex */
public abstract class NetworkConnectionStatus {
    public static final NetworkConnectionStatus CONNECTED = new AnonymousClass1();
    public static final NetworkConnectionStatus TERMINATED = new AnonymousClass2();
    private static final /* synthetic */ NetworkConnectionStatus[] $VALUES = $values();

    /* JADX INFO: renamed from: com.amazon.accesspoint.security.status.NetworkConnectionStatus$1, reason: invalid class name */
    public final enum AnonymousClass1 extends NetworkConnectionStatus {
        private String reason;

        public /* synthetic */ AnonymousClass1() {
            this("CONNECTED", 0);
        }

        private AnonymousClass1(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.accesspoint.security.status.NetworkConnectionStatus
        public String getReason() {
            return this.reason;
        }

        @Override // com.amazon.accesspoint.security.status.NetworkConnectionStatus
        public void setReason(String str) {
            this.reason = str;
        }
    }

    /* JADX INFO: renamed from: com.amazon.accesspoint.security.status.NetworkConnectionStatus$2, reason: invalid class name */
    public final enum AnonymousClass2 extends NetworkConnectionStatus {
        private String reason;

        public /* synthetic */ AnonymousClass2() {
            this("TERMINATED", 1);
        }

        private AnonymousClass2(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.accesspoint.security.status.NetworkConnectionStatus
        public String getReason() {
            return this.reason;
        }

        @Override // com.amazon.accesspoint.security.status.NetworkConnectionStatus
        public void setReason(String str) {
            this.reason = str;
        }
    }

    private static /* synthetic */ NetworkConnectionStatus[] $values() {
        return new NetworkConnectionStatus[]{CONNECTED, TERMINATED};
    }

    private NetworkConnectionStatus(String str, int i2) {
        super(str, i2);
    }

    public /* synthetic */ NetworkConnectionStatus(String str, int i2, int i3) {
        this(str, i2);
    }

    public static NetworkConnectionStatus valueOf(String str) {
        return (NetworkConnectionStatus) Enum.valueOf(NetworkConnectionStatus.class, str);
    }

    public static NetworkConnectionStatus[] values() {
        return (NetworkConnectionStatus[]) $VALUES.clone();
    }

    public abstract String getReason();

    public abstract void setReason(String str);
}
