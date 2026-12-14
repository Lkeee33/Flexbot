package com.amazon.identity.auth.attributes;

import android.content.Context;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.y6;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f918a;

    public b(Context context) {
        this.f918a = context;
    }

    public final String a() {
        o7.b("CorPfmInfo");
        String strD = y6.b(this.f918a, "default_cor_pfm_store").d("default.cor");
        if (strD != null) {
            o7.b("CorPfmInfo");
            return strD;
        }
        o7.b("CorPfmInfo");
        return "US";
    }

    public final void a(CORPFMResponse cORPFMResponse) {
        y6 y6VarB = y6.b(this.f918a, "default_cor_pfm_store");
        y6VarB.a("default.cor", cORPFMResponse.a());
        y6VarB.a("default.pfm", cORPFMResponse.f());
    }

    public final String b() {
        o7.b("CorPfmInfo");
        String strD = y6.b(this.f918a, "default_cor_pfm_store").d("default.pfm");
        if (strD != null) {
            o7.b("CorPfmInfo");
            return strD;
        }
        o7.b("CorPfmInfo");
        return "ATVPDKIKX0DER";
    }

    public final boolean c() {
        y6 y6VarB = y6.b(this.f918a, "default_cor_pfm_store");
        return y6VarB.a("default.cor") || y6VarB.a("default.pfm");
    }
}
