package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3060b;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3062b;

        public final zb a() {
            return new zb(this.f3061a, this.f3062b);
        }

        public final void a(String str) {
            this.f3062b = str;
        }

        public final void a(boolean z2) {
            this.f3061a = z2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SmsRetrieverSupportInfo.SmsRetrieverSupportInfoBuilder(isSupported=");
            sb.append(this.f3061a);
            sb.append(", appHash=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f3062b, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public zb(boolean z2, String str) {
        this.f3059a = z2;
        this.f3060b = str;
    }

    public final String a() {
        return this.f3060b;
    }

    public final boolean b() {
        return this.f3059a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zb)) {
            return false;
        }
        zb zbVar = (zb) obj;
        if (this.f3059a != zbVar.f3059a) {
            return false;
        }
        String str = this.f3060b;
        String str2 = zbVar.f3060b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        int i2 = this.f3059a ? 79 : 97;
        String str = this.f3060b;
        return ((i2 + 59) * 59) + (str == null ? 43 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmsRetrieverSupportInfo(mIsSupported=");
        sb.append(this.f3059a);
        sb.append(", mAppHash=");
        return G$$ExternalSyntheticOutline0.m(sb, this.f3060b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
