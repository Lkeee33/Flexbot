package com.scandit.datacapture.barcode.internal.module.spark.ui.button;

import com.scandit.datacapture.barcode.spark.ui.SparkScanViewState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparkScanViewState f5302a;

    public b(SparkScanViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.f5302a = viewState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f5302a == ((b) obj).f5302a;
    }

    public final int hashCode() {
        return this.f5302a.hashCode();
    }

    public final String toString() {
        return "Expanded(viewState=" + this.f5302a + ')';
    }
}
