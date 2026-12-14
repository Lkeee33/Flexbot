package com.scandit.datacapture.barcode.internal.module.ar.ui.overlay;

import android.view.View;
import com.scandit.datacapture.barcode.ar.ui.highlight.BarcodeArHighlight;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArAugmentation$Highlight {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeArHighlight f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4148b;

    public BarcodeArAugmentation$Highlight(BarcodeArHighlight highlight, View view) {
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f4147a = highlight;
        this.f4148b = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeArAugmentation$Highlight)) {
            return false;
        }
        BarcodeArAugmentation$Highlight barcodeArAugmentation$Highlight = (BarcodeArAugmentation$Highlight) obj;
        return Intrinsics.areEqual(this.f4147a, barcodeArAugmentation$Highlight.f4147a) && Intrinsics.areEqual(this.f4148b, barcodeArAugmentation$Highlight.f4148b);
    }

    public final int hashCode() {
        return this.f4148b.hashCode() + (this.f4147a.hashCode() * 31);
    }

    public final String toString() {
        return "Highlight(highlight=" + this.f4147a + ", view=" + this.f4148b + ')';
    }
}
