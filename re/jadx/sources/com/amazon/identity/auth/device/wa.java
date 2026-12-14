package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2959b;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2961b;

        public final wa a() {
            return new wa(this.f2960a, this.f2961b);
        }

        public final void a(String str) {
            this.f2961b = str;
        }

        public final void a(boolean z2) {
            this.f2960a = z2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RegisterMAPSmsReceiverResult.RegisterMAPSmsReceiverResultBuilder(isRegistered=");
            sb.append(this.f2960a);
            sb.append(", sms=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f2961b, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public wa(boolean z2, String str) {
        this.f2958a = z2;
        this.f2959b = str;
    }

    public final String a() {
        return this.f2959b;
    }

    public final boolean b() {
        return this.f2958a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wa)) {
            return false;
        }
        wa waVar = (wa) obj;
        if (this.f2958a != waVar.f2958a) {
            return false;
        }
        String str = this.f2959b;
        String str2 = waVar.f2959b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        int i2 = this.f2958a ? 79 : 97;
        String str = this.f2959b;
        return ((i2 + 59) * 59) + (str == null ? 43 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RegisterMAPSmsReceiverResult(mIsRegistered=");
        sb.append(this.f2958a);
        sb.append(", mSms=");
        return G$$ExternalSyntheticOutline0.m(sb, this.f2959b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
