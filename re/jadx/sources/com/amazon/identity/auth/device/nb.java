package com.amazon.identity.auth.device;

import a.Q$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f2147b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f2148c = new ArrayList();

    public nb(String str) {
        this.f2146a = str;
    }

    public final nb a(String str) {
        this.f2148c.add(str);
        return this;
    }

    public final nb a(String str, String str2) {
        this.f2147b.add(str);
        this.f2148c.add(str + " " + str2);
        return this;
    }

    public final String a() {
        String str = this.f2146a;
        ArrayList arrayList = this.f2148c;
        return Q$$ExternalSyntheticOutline0.m("CREATE TABLE IF NOT EXISTS ", str, " (", arrayList == null ? null : TextUtils.join(", ", arrayList), ");");
    }

    public final String toString() {
        String str = this.f2146a;
        ArrayList arrayList = this.f2148c;
        return Q$$ExternalSyntheticOutline0.m("CREATE TABLE ", str, " (", arrayList == null ? null : TextUtils.join(", ", arrayList), ");");
    }
}
