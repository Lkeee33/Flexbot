package com.google.android.play.integrity.internal;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.minerva.JourneyMinervaEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class d {
    public static final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt(MAPWebViewEventHelper.KEY_EVENT_TYPE, fVar.a());
            bundle.putLong(JourneyMinervaEmitter.KEY_EVENT_TIMESTAMP, fVar.b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static final void b(int i2, List list) {
        list.add(f.c(i2, System.currentTimeMillis()));
    }
}
