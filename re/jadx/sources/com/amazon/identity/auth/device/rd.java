package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class rd {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2340b;

        public final a a(String str) {
            this.f2339a = str;
            return this;
        }

        public final rd a() {
            return new rd();
        }

        public final a b(String str) {
            this.f2340b = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WhatsAppZeroTapErrorData.WhatsAppZeroTapErrorDataBuilder(errorKey=");
            sb.append(this.f2339a);
            sb.append(", errorMessage=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f2340b, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static a a() {
        return new a();
    }
}
