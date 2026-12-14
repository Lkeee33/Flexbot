package com.scandit.datacapture.barcode.internal.module.ui;

import android.view.View;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* JADX INFO: loaded from: classes19.dex */
public final class f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((View) obj2).getZ()), Float.valueOf(((View) obj).getZ()));
    }
}
