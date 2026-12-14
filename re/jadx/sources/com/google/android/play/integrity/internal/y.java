package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class y extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IBinder f3314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ab f3315b;

    public y(ab abVar, IBinder iBinder) {
        this.f3315b = abVar;
        this.f3314a = iBinder;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        ac acVar = this.f3315b.f3280a;
        acVar.f3295o = (IInterface) acVar.f3290j.a(this.f3314a);
        ac.r(acVar);
        acVar.f3288h = false;
        Iterator it = acVar.f3285e.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        acVar.f3285e.clear();
    }
}
