package com.amazon.identity.auth.device;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1861f;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1865d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f1866e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1867f;

        public final a a(String str) {
            this.f1863b = str;
            return this;
        }

        public final h5 a() {
            return new h5(this.f1867f, this.f1862a, this.f1863b, this.f1864c, this.f1865d, this.f1866e);
        }

        public final a b() {
            this.f1867f = 2;
            return this;
        }

        public final a b(String str) {
            this.f1865d = str;
            return this;
        }

        public final a c(String str) {
            this.f1866e = str;
            return this;
        }

        public final a d(String str) {
            this.f1862a = str;
            return this;
        }

        public final a e(String str) {
            this.f1864c = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DigitalIdResponse.DigitalIdResponseBuilder(ivvWorkflowId=");
            sb.append(this.f1862a);
            sb.append(", attemptId=");
            sb.append(this.f1863b);
            sb.append(", status=");
            sb.append(this.f1864c);
            sb.append(", errorCode=");
            sb.append(this.f1865d);
            sb.append(", errorMessage=");
            sb.append(this.f1866e);
            sb.append(", jsBridgeVersion=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.f1867f, sb);
        }
    }

    public h5(int i2, String str, String str2, String str3, String str4, String str5) {
        this.f1856a = str;
        this.f1857b = str2;
        this.f1858c = str3;
        this.f1859d = str4;
        this.f1860e = str5;
        this.f1861f = i2;
    }

    public static a a() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        if (this.f1861f != h5Var.f1861f) {
            return false;
        }
        String str = this.f1856a;
        String str2 = h5Var.f1856a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f1857b;
        String str4 = h5Var.f1857b;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.f1858c;
        String str6 = h5Var.f1858c;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        String str7 = this.f1859d;
        String str8 = h5Var.f1859d;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.f1860e;
        String str10 = h5Var.f1860e;
        return str9 != null ? str9.equals(str10) : str10 == null;
    }

    public final int hashCode() {
        int i2 = this.f1861f + 59;
        String str = this.f1856a;
        int iHashCode = (i2 * 59) + (str == null ? 43 : str.hashCode());
        String str2 = this.f1857b;
        int iHashCode2 = (iHashCode * 59) + (str2 == null ? 43 : str2.hashCode());
        String str3 = this.f1858c;
        int iHashCode3 = (iHashCode2 * 59) + (str3 == null ? 43 : str3.hashCode());
        String str4 = this.f1859d;
        int i3 = iHashCode3 * 59;
        int iHashCode4 = str4 == null ? 43 : str4.hashCode();
        String str5 = this.f1860e;
        return ((i3 + iHashCode4) * 59) + (str5 != null ? str5.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DigitalIdResponse(mIvvWorkflowId=");
        sb.append(this.f1856a);
        sb.append(", mAttemptId=");
        sb.append(this.f1857b);
        sb.append(", mStatus=");
        sb.append(this.f1858c);
        sb.append(", mErrorCode=");
        sb.append(this.f1859d);
        sb.append(", mErrorMessage=");
        sb.append(this.f1860e);
        sb.append(", mJsBridgeVersion=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.f1861f, sb);
    }
}
