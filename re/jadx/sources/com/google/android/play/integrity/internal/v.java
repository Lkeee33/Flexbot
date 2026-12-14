package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class v extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ac f3313a;

    public v(ac acVar) {
        this.f3313a = acVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        synchronized (this.f3313a.f3287g) {
            try {
                if (this.f3313a.f3293m.get() > 0 && this.f3313a.f3293m.decrementAndGet() > 0) {
                    this.f3313a.f3283c.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                ac acVar = this.f3313a;
                if (acVar.f3295o != null) {
                    acVar.f3283c.c("Unbind from service.", new Object[0]);
                    ac acVar2 = this.f3313a;
                    acVar2.f3282b.unbindService(acVar2.f3294n);
                    this.f3313a.f3288h = false;
                    this.f3313a.f3295o = null;
                    this.f3313a.f3294n = null;
                }
                this.f3313a.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
