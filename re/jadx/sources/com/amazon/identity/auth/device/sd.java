package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class sd {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2408b;

        public final a a(String str) {
            this.f2408b = str;
            return this;
        }

        public final a a(boolean z2) {
            this.f2407a = z2;
            return this;
        }

        public final sd a() {
            return new sd();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WhatsAppZeroTapOtpData.WhatsAppZeroTapOtpDataBuilder(isRegistered=");
            sb.append(this.f2407a);
            sb.append(", otp=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f2408b, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static a a() {
        return new a();
    }
}
