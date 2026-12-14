package com.scandit.datacapture.barcode.internal.module.spark.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes19.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5208a = new ArrayList();

    @Override // com.scandit.datacapture.barcode.internal.module.spark.internal.d
    public final void a() {
        ArrayList arrayList = this.f5208a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a();
        }
        arrayList.clear();
    }
}
