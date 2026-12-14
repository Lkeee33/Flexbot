package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1313c;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1316c;

        public final a a(String str) {
            this.f1315b = str;
            return this;
        }

        public final b5 a() {
            return new b5(this.f1314a, this.f1315b, this.f1316c);
        }

        public final a b(String str) {
            this.f1314a = str;
            return this;
        }

        public final a c(String str) {
            this.f1316c = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DigitalIdCredentialRequest.DigitalIdCredentialRequestBuilder(ivvWorkflowId=");
            sb.append(this.f1314a);
            sb.append(", attemptId=");
            sb.append(this.f1315b);
            sb.append(", referenceHeader=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f1316c, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public b5(String str, String str2, String str3) {
        this.f1311a = str;
        this.f1312b = str2;
        this.f1313c = str3;
    }

    public static a a() {
        return new a();
    }

    public final String b() {
        return this.f1312b;
    }

    public final String c() {
        return this.f1311a;
    }

    public final String d() {
        return this.f1313c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b5)) {
            return false;
        }
        b5 b5Var = (b5) obj;
        String str = this.f1311a;
        String str2 = b5Var.f1311a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f1312b;
        String str4 = b5Var.f1312b;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.f1313c;
        String str6 = b5Var.f1313c;
        return str5 != null ? str5.equals(str6) : str6 == null;
    }

    public final int hashCode() {
        String str = this.f1311a;
        int iHashCode = str == null ? 43 : str.hashCode();
        String str2 = this.f1312b;
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = str2 == null ? 43 : str2.hashCode();
        String str3 = this.f1313c;
        return ((i2 + iHashCode2) * 59) + (str3 != null ? str3.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DigitalIdCredentialRequest(mIvvWorkflowId=");
        sb.append(this.f1311a);
        sb.append(", mAttemptId=");
        sb.append(this.f1312b);
        sb.append(", mReferenceHeader=");
        return G$$ExternalSyntheticOutline0.m(sb, this.f1313c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
