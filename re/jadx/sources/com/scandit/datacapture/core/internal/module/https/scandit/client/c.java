package com.scandit.datacapture.core.internal.module.https.scandit.client;

import com.scandit.datacapture.core.internal.module.https.scandit.X;
import com.scandit.datacapture.core.internal.module.https.scandit.Y;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class c implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f6357a;

    public c(e eVar) {
        this.f6357a = eVar;
    }

    @Override // com.scandit.datacapture.core.internal.module.https.scandit.Y
    public final void a(X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = this.f6357a.f6364f.iterator();
        while (it.hasNext()) {
            try {
                ((Y) it.next()).a(event);
            } catch (Throwable unused) {
            }
        }
    }
}
