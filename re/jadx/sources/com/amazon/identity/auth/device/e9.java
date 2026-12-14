package com.amazon.identity.auth.device;

import android.content.Context;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ub f1534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ob f1535b;

    public e9(Context context) {
        ub ubVarA = ub.a(context);
        this.f1534a = ubVarA;
        this.f1535b = (ob) ubVarA.getSystemService("dcp_device_info");
    }

    public final ub a() {
        return this.f1534a;
    }

    public final ob b() {
        return this.f1535b;
    }
}
