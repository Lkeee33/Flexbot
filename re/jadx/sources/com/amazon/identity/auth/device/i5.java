package com.amazon.identity.auth.device;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1903f;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f1908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f1909f;

        public final a a(String str) {
            this.f1905b = str;
            return this;
        }

        public final i5 a() {
            return new i5(this.f1904a, this.f1905b, this.f1906c, this.f1907d, this.f1908e, this.f1909f);
        }

        public final a b() {
            this.f1907d = "ANDROID_APP";
            return this;
        }

        public final a b(String str) {
            this.f1908e = str;
            return this;
        }

        public final a c(String str) {
            this.f1904a = str;
            return this;
        }

        public final a d(String str) {
            this.f1909f = str;
            return this;
        }

        public final a e(String str) {
            this.f1906c = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DigitalIdSubmissionRequest.DigitalIdSubmissionRequestBuilder(ivvWorkflowId=");
            sb.append(this.f1904a);
            sb.append(", attemptId=");
            sb.append(this.f1905b);
            sb.append(", responseType=");
            sb.append(this.f1906c);
            sb.append(", credentialType=");
            sb.append(this.f1907d);
            sb.append(", encryptedData=");
            sb.append(this.f1908e);
            sb.append(", referenceHeader=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f1909f, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public i5(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f1898a = str;
        this.f1899b = str2;
        this.f1900c = str3;
        this.f1901d = str4;
        this.f1902e = str5;
        this.f1903f = str6;
    }

    public static a a() {
        return new a();
    }

    public final String b() {
        return this.f1899b;
    }

    public final String c() {
        return this.f1901d;
    }

    public final String d() {
        return this.f1902e;
    }

    public final String e() {
        return this.f1898a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i5)) {
            return false;
        }
        i5 i5Var = (i5) obj;
        String str = this.f1898a;
        String str2 = i5Var.f1898a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f1899b;
        String str4 = i5Var.f1899b;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.f1900c;
        String str6 = i5Var.f1900c;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        String str7 = this.f1901d;
        String str8 = i5Var.f1901d;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.f1902e;
        String str10 = i5Var.f1902e;
        if (str9 != null ? !str9.equals(str10) : str10 != null) {
            return false;
        }
        String str11 = this.f1903f;
        String str12 = i5Var.f1903f;
        return str11 != null ? str11.equals(str12) : str12 == null;
    }

    public final String f() {
        return this.f1903f;
    }

    public final String g() {
        return this.f1900c;
    }

    public final int hashCode() {
        String str = this.f1898a;
        int iHashCode = str == null ? 43 : str.hashCode();
        String str2 = this.f1899b;
        int iHashCode2 = ((iHashCode + 59) * 59) + (str2 == null ? 43 : str2.hashCode());
        String str3 = this.f1900c;
        int iHashCode3 = (iHashCode2 * 59) + (str3 == null ? 43 : str3.hashCode());
        String str4 = this.f1901d;
        int iHashCode4 = (iHashCode3 * 59) + (str4 == null ? 43 : str4.hashCode());
        String str5 = this.f1902e;
        int i2 = iHashCode4 * 59;
        int iHashCode5 = str5 == null ? 43 : str5.hashCode();
        String str6 = this.f1903f;
        return ((i2 + iHashCode5) * 59) + (str6 != null ? str6.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DigitalIdSubmissionRequest(mIvvWorkflowId=");
        sb.append(this.f1898a);
        sb.append(", mAttemptId=");
        sb.append(this.f1899b);
        sb.append(", mResponseType=");
        sb.append(this.f1900c);
        sb.append(", mCredentialType=");
        sb.append(this.f1901d);
        sb.append(", mEncryptedData=");
        sb.append(this.f1902e);
        sb.append(", mReferenceHeader=");
        return G$$ExternalSyntheticOutline0.m(sb, this.f1903f, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
