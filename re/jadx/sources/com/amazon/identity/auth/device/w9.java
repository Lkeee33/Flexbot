package com.amazon.identity.auth.device;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class w9 {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v9 f2957b;

        public final a a(v9 v9Var) {
            this.f2957b = v9Var;
            return this;
        }

        public final w9 a() {
            return new w9();
        }

        public final a b() {
            this.f2956a = "password";
            return this;
        }

        public final String toString() {
            return "PasswordAuthWrapper.PasswordAuthWrapperBuilder(responseType=" + this.f2956a + ", response=" + this.f2957b + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static a a() {
        return new a();
    }
}
