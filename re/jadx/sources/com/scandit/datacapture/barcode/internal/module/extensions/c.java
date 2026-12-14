package com.scandit.datacapture.barcode.internal.module.extensions;

import android.util.SparseArray;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class c {
    public static final void a(SparseArray sparseArray, Function1 action) {
        Intrinsics.checkNotNullParameter(sparseArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object objValueAt = sparseArray.valueAt(i2);
            if (objValueAt != null) {
                action.invoke(objValueAt);
            }
        }
    }
}
