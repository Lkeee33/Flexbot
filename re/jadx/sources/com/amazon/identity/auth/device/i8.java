package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f1915a = new HashMap();

    public i8(String str) {
        a(str);
    }

    private void a(String str) {
        try {
            String query = new URL(str).getQuery();
            if (TextUtils.isEmpty(query)) {
                return;
            }
            for (String str2 : query.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length > 1) {
                    this.f1915a.put(strArrSplit[0], URLDecoder.decode(strArrSplit[1]));
                }
            }
        } catch (MalformedURLException e2) {
            throw new RuntimeException("Exception parsing Open ID redirect URL: " + e2, e2);
        }
    }

    public final String a() {
        if ("device_auth_access".equalsIgnoreCase(g())) {
            o7.b("OpenIdResponse");
            if (this.f1915a.containsKey("openid.oa2.access_token")) {
                return (String) this.f1915a.get("openid.oa2.access_token");
            }
        }
        return null;
    }

    public final String b() {
        return (String) this.f1915a.get("account_pool");
    }

    public final String c() {
        return (String) this.f1915a.get("openid.oa2.authorization_code");
    }

    public final String d() {
        return (String) this.f1915a.get(MAPAccountManager.KEY_CLAIM_TYPE);
    }

    public final String e() {
        if (!this.f1915a.containsKey("openid.identity")) {
            return null;
        }
        String str = (String) this.f1915a.get("openid.identity");
        return str.substring(str.lastIndexOf("/") + 1);
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        HashMap map = this.f1915a;
        if (map != null) {
            for (String str : map.keySet()) {
                if (!TextUtils.equals(str, "openid.oa2.scope") && !TextUtils.equals(str, "openid.oa2.access_token")) {
                    bundle.putString(str, (String) this.f1915a.get(str));
                }
            }
        }
        return bundle;
    }

    public final String g() {
        String str = this.f1915a.containsKey("openid.oa2.scope") ? (String) this.f1915a.get("openid.oa2.scope") : "openid.oa2.authorization_code";
        o7.b("OpenIdResponse");
        return str;
    }

    public final Boolean h() {
        return "1".equalsIgnoreCase((String) this.f1915a.get("new_account")) ? Boolean.TRUE : Boolean.FALSE;
    }
}
