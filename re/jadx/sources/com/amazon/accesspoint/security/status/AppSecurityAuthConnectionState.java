package com.amazon.accesspoint.security.status;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes22.dex */
public abstract class AppSecurityAuthConnectionState {
    public static final AppSecurityAuthConnectionState APP_SECURITY_AUTH_CONNECTION_AUTHENTICATED = new AnonymousClass1();
    public static final AppSecurityAuthConnectionState APP_SECURITY_AUTH_CONNECTION_TERMINATED = new AnonymousClass2();
    private static final /* synthetic */ AppSecurityAuthConnectionState[] $VALUES = $values();

    /* JADX INFO: renamed from: com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState$1, reason: invalid class name */
    public final enum AnonymousClass1 extends AppSecurityAuthConnectionState {
        private String reason;

        public /* synthetic */ AnonymousClass1() {
            this("APP_SECURITY_AUTH_CONNECTION_AUTHENTICATED", 0);
        }

        private AnonymousClass1(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState
        public String getReason() {
            return this.reason;
        }

        @Override // com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState
        public void setReason(String str) {
            this.reason = str;
        }
    }

    /* JADX INFO: renamed from: com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState$2, reason: invalid class name */
    public final enum AnonymousClass2 extends AppSecurityAuthConnectionState {
        private String reason;

        public /* synthetic */ AnonymousClass2() {
            this("APP_SECURITY_AUTH_CONNECTION_TERMINATED", 1);
        }

        private AnonymousClass2(String str, int i2) {
            super(str, i2, 0);
        }

        @Override // com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState
        public String getReason() {
            return this.reason;
        }

        @Override // com.amazon.accesspoint.security.status.AppSecurityAuthConnectionState
        public void setReason(String str) {
            this.reason = str;
        }
    }

    private static /* synthetic */ AppSecurityAuthConnectionState[] $values() {
        return new AppSecurityAuthConnectionState[]{APP_SECURITY_AUTH_CONNECTION_AUTHENTICATED, APP_SECURITY_AUTH_CONNECTION_TERMINATED};
    }

    private AppSecurityAuthConnectionState(String str, int i2) {
        super(str, i2);
    }

    public /* synthetic */ AppSecurityAuthConnectionState(String str, int i2, int i3) {
        this(str, i2);
    }

    public static AppSecurityAuthConnectionState valueOf(String str) {
        return (AppSecurityAuthConnectionState) Enum.valueOf(AppSecurityAuthConnectionState.class, str);
    }

    public static AppSecurityAuthConnectionState[] values() {
        return (AppSecurityAuthConnectionState[]) $VALUES.clone();
    }

    public abstract String getReason();

    public abstract void setReason(String str);
}
