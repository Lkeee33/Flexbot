package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPCallbackErrorException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2869d;

    /* JADX INFO: compiled from: DCP */
    public interface a {
        v a();
    }

    public static v a() {
        o7.b("AccountRecoverContext");
        v vVar = new v();
        vVar.f2869d = "action_confirm_credential";
        return vVar;
    }

    public static v a(Bundle bundle) {
        v vVarA = a().a(bundle.getString("com.amazon.dcp.sso.property.account.acctId"));
        vVarA.f2867b = bundle.getString("key_recover_context_reason");
        vVarA.f2868c = bundle.getString("key_recover_context_url");
        vVarA.f2869d = bundle.getString("key_recover_context_action");
        return vVarA;
    }

    public static v a(MAPCallbackErrorException mAPCallbackErrorException) {
        Bundle bundle;
        Bundle errorBundle = mAPCallbackErrorException.getErrorBundle();
        if (errorBundle == null || (bundle = errorBundle.getBundle("com.amazon.identity.mobi.account.recover.context")) == null) {
            return null;
        }
        return a(bundle);
    }

    public final v a(String str) {
        o7.b("AccountRecoverContext", "Building an account recover context bundle for: ***" + str.substring(str.length() - Math.min(2, str.length())));
        this.f2866a = str;
        return this;
    }

    public final v b(String str) {
        t7.a("BuildAccountRecoverContext:" + str);
        this.f2867b = str;
        return this;
    }

    public final String b() {
        return this.f2866a;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("com.amazon.dcp.sso.property.account.acctId", this.f2866a);
        bundle.putString("key_recover_context_reason", this.f2867b);
        bundle.putString("key_recover_context_url", this.f2868c);
        bundle.putString("key_recover_context_action", this.f2869d);
        return bundle;
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putBundle("com.amazon.identity.mobi.account.recover.context", c());
        return bundle;
    }
}
