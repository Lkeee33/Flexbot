package com.amazon.identity.auth.device.framework;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MAPSmsReceiver f1736b;

    public j(MAPSmsReceiver mAPSmsReceiver, String str) {
        this.f1736b = mAPSmsReceiver;
        this.f1735a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1736b.f1679b.loadUrl("javascript:submitVerificationCode('" + this.f1735a + "')");
    }
}
