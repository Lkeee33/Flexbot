package com.amazon.identity.auth.device;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.identity.mobi.common.utils.StringUtils;
import com.amazon.identity.mobi.common.utils.json.JSONUtils;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.json.JSONException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2840c;

    /* JADX INFO: compiled from: DCP */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2843c;

        public final a a(String str) {
            this.f2842b = str;
            return this;
        }

        public final a a(boolean z2) {
            this.f2843c = z2;
            return this;
        }

        public final u9 a() {
            return new u9(this.f2841a, this.f2842b, this.f2843c);
        }

        public final a b(String str) {
            this.f2841a = str;
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PasswordAuthResponse.PasswordAuthResponseBuilder(userId=");
            sb.append(this.f2841a);
            sb.append(", password=");
            sb.append(this.f2842b);
            sb.append(", passkeyExist=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.f2843c, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public u9(String str, String str2, boolean z2) {
        this.f2838a = str;
        this.f2839b = str2;
        this.f2840c = z2;
    }

    public static a a() {
        return new a();
    }

    public final String b() throws JSONException {
        if (TextUtils.isEmpty(this.f2838a) || TextUtils.isEmpty(this.f2839b)) {
            throw new JSONException("Failed to generate JSON response for password credential");
        }
        return JSONUtils.serializeObjectToJson(w9.a().b().a(v9.a().c(StringUtils.encodeToBase64URL(this.f2838a)).b(StringUtils.encodeToBase64URL(this.f2839b)).a(String.valueOf(this.f2840c)).a()).a());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) obj;
        if (this.f2840c != u9Var.f2840c) {
            return false;
        }
        String str = this.f2838a;
        String str2 = u9Var.f2838a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f2839b;
        String str4 = u9Var.f2839b;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public final int hashCode() {
        int i2 = this.f2840c ? 79 : 97;
        String str = this.f2838a;
        int i3 = (i2 + 59) * 59;
        int iHashCode = str == null ? 43 : str.hashCode();
        String str2 = this.f2839b;
        return ((i3 + iHashCode) * 59) + (str2 != null ? str2.hashCode() : 43);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasswordAuthResponse(mUserId=");
        sb.append(this.f2838a);
        sb.append(", mPassword=");
        sb.append(this.f2839b);
        sb.append(", mPasskeyExist=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.f2840c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
