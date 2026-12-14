package com.amazon.identity.auth.device;

import android.text.TextUtils;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class l implements pa<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, com.amazon.identity.auth.device.storage.h<String>> f2055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, com.amazon.identity.auth.device.storage.h<String>> f2056d;

    public l(String str, String str2) {
        this(str, str2, new HashMap());
    }

    public l(String str, String str2, HashMap map) {
        this(str, str2, map, new HashMap());
    }

    public l(String str, String str2, Map<String, com.amazon.identity.auth.device.storage.h<String>> map, Map<String, com.amazon.identity.auth.device.storage.h<String>> map2) {
        this.f2053a = str;
        this.f2054b = str2;
        this.f2055c = map;
        this.f2056d = map2;
    }

    @Override // com.amazon.identity.auth.device.pa
    public final pa a() {
        return new l(this.f2053a, this.f2054b, x5.a((Map) this.f2055c), x5.a((Map) this.f2056d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (TextUtils.equals(this.f2053a, lVar.f2053a) && TextUtils.equals(this.f2054b, lVar.f2054b) && x5.a(this.f2055c, lVar.f2055c) && x5.a(this.f2056d, lVar.f2056d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2053a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f2054b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, com.amazon.identity.auth.device.storage.h<String>> map = this.f2056d;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, com.amazon.identity.auth.device.storage.h<String>> map2 = this.f2055c;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f2053a;
        String str2 = this.f2054b;
        return MetricSchema$$ExternalSyntheticOutline1.m(MetricSchema$$ExternalSyntheticOutline2.m("DirectedId: ", str, ", Display Name: ", str2, ", userdata: "), this.f2055c.toString(), ", tokens: ", this.f2056d.toString());
    }
}
