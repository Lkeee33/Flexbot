package com.scandit.datacapture.barcode.internal.module.ar.ui.overlay;

import android.view.View;
import com.scandit.datacapture.barcode.ar.ui.annotations.BarcodeArAnnotation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArAugmentation$Annotation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeArAnnotation f4145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4146b;

    public BarcodeArAugmentation$Annotation(BarcodeArAnnotation annotation, View view) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f4145a = annotation;
        this.f4146b = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeArAugmentation$Annotation)) {
            return false;
        }
        BarcodeArAugmentation$Annotation barcodeArAugmentation$Annotation = (BarcodeArAugmentation$Annotation) obj;
        return Intrinsics.areEqual(this.f4145a, barcodeArAugmentation$Annotation.f4145a) && Intrinsics.areEqual(this.f4146b, barcodeArAugmentation$Annotation.f4146b);
    }

    public final int hashCode() {
        return this.f4146b.hashCode() + (this.f4145a.hashCode() * 31);
    }

    public final String toString() {
        return "Annotation(annotation=" + this.f4145a + ", view=" + this.f4146b + ')';
    }
}
