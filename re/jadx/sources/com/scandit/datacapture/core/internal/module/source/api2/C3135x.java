package com.scandit.datacapture.core.internal.module.source.api2;

import android.util.Size;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* JADX INFO: renamed from: com.scandit.datacapture.core.internal.module.source.api2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3135x implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Size size = (Size) obj;
        Size size2 = (Size) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(size.getHeight() * size.getWidth()), Integer.valueOf(size2.getHeight() * size2.getWidth()));
    }
}
