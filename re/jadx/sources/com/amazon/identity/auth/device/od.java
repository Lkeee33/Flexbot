package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class od {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2177b;

        public final a a(String str) {
            this.f2177b = str;
            return this;
        }

        public final a a(boolean z2) {
            this.f2176a = z2;
            return this;
        }

        public final od a() {
            return new od();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WhatsAppAutoreadSupportInfoData.WhatsAppAutoreadSupportInfoDataBuilder(isWhatsAppAutoreadEnabled=");
            sb.append(this.f2176a);
            sb.append(", appHash=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f2177b, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static a a() {
        return new a();
    }
}
