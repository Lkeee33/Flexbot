package com.amazon.identity.auth.device.framework;

import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MAPSmsReceiver f1727b;

    public g(MAPSmsReceiver mAPSmsReceiver, String str) {
        this.f1727b = mAPSmsReceiver;
        this.f1726a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1727b) {
            try {
                o7.b("MAPSmsReceiver", "check if we can submit code: " + this.f1727b.f1683f);
                if (this.f1727b.f1683f != null) {
                    o7.b("MAPSmsReceiver", "Start submit code");
                    this.f1727b.f1682e = true;
                    MAPSmsReceiver.a(this.f1727b, this.f1726a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
