package com.scandit.datacapture.core.ui.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes19.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Choreographer f7443b = Choreographer.getInstance();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c$$ExternalSyntheticLambda0 f7444c = new Choreographer.FrameCallback() { // from class: com.scandit.datacapture.core.ui.animation.c$$ExternalSyntheticLambda0
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j2) {
            a aVar = this.f$0.f7442a;
            aVar.f7441a.f7450e = SystemClock.uptimeMillis();
            d dVar = aVar.f7441a;
            long j3 = dVar.f7450e;
            HashMap map = dVar.f7446a;
            ArrayList arrayList = dVar.f7447b;
            long jUptimeMillis = SystemClock.uptimeMillis();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                b bVar = (b) arrayList.get(i2);
                if (bVar != null) {
                    Long l2 = (Long) map.get(bVar);
                    if (l2 == null) {
                        bVar.doAnimationFrame(j3);
                    } else if (l2.longValue() < jUptimeMillis) {
                        map.remove(bVar);
                        bVar.doAnimationFrame(j3);
                    }
                }
            }
            if (dVar.f7451f) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                dVar.f7451f = false;
            }
            if (arrayList.size() > 0) {
                if (dVar.f7449d == null) {
                    dVar.f7449d = new c(dVar.f7448c);
                }
                c cVar = dVar.f7449d;
                cVar.f7443b.postFrameCallback(cVar.f7444c);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r1v2, types: [com.scandit.datacapture.core.ui.animation.c$$ExternalSyntheticLambda0] */
    public c(a aVar) {
        this.f7442a = aVar;
    }
}
