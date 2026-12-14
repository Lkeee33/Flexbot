package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class v9 {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2908c;

        public final a a(String str) {
            this.f2908c = str;
            return this;
        }

        public final v9 a() {
            return new v9();
        }

        public final a b(String str) {
            this.f2907b = str;
            return this;
        }

        public final a c(String str) {
            this.f2906a = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PasswordAuthResponseData.PasswordAuthResponseDataBuilder(user=");
            sb.append(this.f2906a);
            sb.append(", password=");
            sb.append(this.f2907b);
            sb.append(", hasPasskey=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f2908c, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static a a() {
        return new a();
    }
}
