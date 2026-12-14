package com.withpersona.sdk2.inquiry.shared;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AdapterHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ViewTypeGenerator {
    public final int baseType;
    public final AtomicInteger nextViewType = new AtomicInteger(0);

    public ViewTypeGenerator(int i2) {
        this.baseType = i2;
    }
}
