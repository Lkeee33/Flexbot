package com.amazon.identity.auth.device.framework;

import com.amazon.identity.auth.device.e8;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f1733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ MAPSmsReceiver f1734c;

    public i(MAPSmsReceiver mAPSmsReceiver, String str, int i2) {
        this.f1734c = mAPSmsReceiver;
        this.f1732a = str;
        this.f1733b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e8 e8Var = pc.f2214a;
        try {
            Thread.sleep(500L);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            o7.a("MAPSmsReceiver", "Interrupted when wait for submitVerificationCode", new InterruptedException());
        }
        MAPSmsReceiver.a(this.f1734c, this.f1732a, this.f1733b + 1);
    }
}
