package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPConfigKeys;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class c7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c7 f1391b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1392a;

    private c7(Bundle bundle) {
        this.f1392a = bundle.getInt(MAPConfigKeys.MAPConfigUI.SYSTEM_BAR_COLOR);
    }

    public static synchronized void a(Bundle bundle) {
        if (f1391b == null) {
            f1391b = new c7(bundle);
        }
    }

    public static synchronized c7 b() {
        return f1391b;
    }

    public final int a() {
        return this.f1392a;
    }
}
