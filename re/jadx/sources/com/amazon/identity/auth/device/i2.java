package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1897e;

    public i2(String str, String str2, String str3, String str4, String str5) {
        this.f1893a = str;
        this.f1895c = str3;
        this.f1894b = a(str2);
        this.f1896d = str4;
        this.f1897e = str5;
    }

    private static String a(String str) {
        try {
            return new URL(str).toString();
        } catch (MalformedURLException unused) {
            o7.d("AuthenticationChallenge", " Malformed URL received: " + str);
            return null;
        }
    }

    public final String a() {
        return this.f1897e;
    }

    public final void a(Bundle bundle) {
        String str = this.f1897e;
        if (str != null) {
            bundle.putString(MAPAccountManager.KEY_AUTH_DATA_ADDITIONAL_INFO, str);
        }
    }

    public final String b() {
        return this.f1893a;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("com.amazon.identity.auth.ChallengeException.Reason", this.f1893a);
        bundle.putString("com.amazon.identity.auth.ChallengeException.oAuthURI", this.f1894b);
        bundle.putString("com.amazon.identity.auth.ChallengeException.Context", this.f1895c);
        bundle.putString("com.amazon.identity.auth.ChallengeException.requiredAuthenticationMethod", this.f1896d);
        bundle.putString(MAPAccountManager.KEY_AUTH_DATA_ADDITIONAL_INFO, this.f1897e);
        return bundle;
    }
}
