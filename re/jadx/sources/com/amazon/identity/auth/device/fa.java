package com.amazon.identity.auth.device;

import android.content.Context;
import android.text.TextUtils;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.MAPCookie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class fa extends s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1584a;

    public fa(Context context) {
        this.f1584a = context;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final List<MAPCookie> a(String str, String str2, String str3, String str4) {
        o7.a("GenericCookieDataStore", "Getting actor cookies is not supported in pre-merge devices, returning null");
        return null;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final Map a(String str, String str2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            o7.b("GenericCookieDataStore");
            return Collections.EMPTY_MAP;
        }
        b(str, str2, (String) null, arrayList);
        return Collections.EMPTY_MAP;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final void a(String str, String str2, String str3, String str4, List<MAPCookie> list) {
        o7.a("GenericCookieDataStore", "Setting actor cookies is not supported in pre-merge devices, do nothing.");
    }

    @Override // com.amazon.identity.auth.device.s3
    public final boolean a(ub ubVar, String str) {
        return new y6(ubVar, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.identity.auth.device.cookiekeys.namespace#", str)).a();
    }

    @Override // com.amazon.identity.auth.device.s3
    public final ArrayList b(String str, String str2, String str3) {
        ArrayList arrayListA;
        String strD = (TextUtils.isEmpty(str) ? new y6(this.f1584a, "com.amazon.identity.auth.device.cookiekeys.namespace.nonAuth") : new y6(this.f1584a, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.identity.auth.device.cookiekeys.namespace#", str))).d(str2);
        if (TextUtils.isEmpty(strD)) {
            arrayListA = new ArrayList();
        } else {
            arrayListA = strD.startsWith("[") ? w3.a(strD, str) : w3.b(strD, str);
        }
        if (!TextUtils.isEmpty(strD) && !strD.startsWith("[")) {
            pc.c(new ea(this, str, str2, str3, new ArrayList(arrayListA)));
        }
        return arrayListA;
    }

    @Override // com.amazon.identity.auth.device.s3
    public final void b(String str, String str2, String str3, List<MAPCookie> list) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strA = w3.a(list);
        if (zIsEmpty) {
            new y6(this.f1584a, "com.amazon.identity.auth.device.cookiekeys.namespace.nonAuth").a(str2, strA);
        } else {
            new y6(this.f1584a, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("com.amazon.identity.auth.device.cookiekeys.namespace#", str)).a(str2, strA);
        }
    }
}
