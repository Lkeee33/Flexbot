package com.amazon.identity.auth.device.api;

import android.content.Context;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.ub;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class MAPDebugManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ub f1250a;

    public MAPDebugManager(Context context) {
        this.f1250a = ub.a(context);
    }

    public String getDeviceSnapshot() {
        o7.b("MAPDebugManager", "GetDeviceSnapshot API called");
        return this.f1250a.a().c();
    }
}
