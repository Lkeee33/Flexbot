package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class qd {

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2279a;

        public final a a(String str) {
            this.f2279a = str;
            return this;
        }

        public final qd a() {
            return new qd();
        }

        public final String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("WhatsAppOneTapOtpData.WhatsAppOneTapOtpDataBuilder(otp="), this.f2279a, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static a a() {
        return new a();
    }
}
