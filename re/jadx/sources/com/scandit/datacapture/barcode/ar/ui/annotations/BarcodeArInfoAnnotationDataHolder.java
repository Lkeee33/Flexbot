package com.scandit.datacapture.barcode.ar.ui.annotations;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationAnchor;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArInfoAnnotationDataHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BarcodeArInfoAnnotationWidthPreset f3548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BarcodeArInfoAnnotationAnchor f3549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f3553g;

    public BarcodeArInfoAnnotationDataHolder(String str, BarcodeArInfoAnnotationWidthPreset width, BarcodeArInfoAnnotationAnchor anchor, boolean z2, int i2, boolean z3, Function0<Unit> annotationTapped) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(annotationTapped, "annotationTapped");
        this.f3547a = str;
        this.f3548b = width;
        this.f3549c = anchor;
        this.f3550d = z2;
        this.f3551e = i2;
        this.f3552f = z3;
        this.f3553g = annotationTapped;
    }

    public static BarcodeArInfoAnnotationDataHolder copy$default(BarcodeArInfoAnnotationDataHolder barcodeArInfoAnnotationDataHolder, String str, BarcodeArInfoAnnotationWidthPreset width, BarcodeArInfoAnnotationAnchor anchor, boolean z2, int i2, boolean z3, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = barcodeArInfoAnnotationDataHolder.f3547a;
        }
        if ((i3 & 2) != 0) {
            width = barcodeArInfoAnnotationDataHolder.f3548b;
        }
        if ((i3 & 4) != 0) {
            anchor = barcodeArInfoAnnotationDataHolder.f3549c;
        }
        if ((i3 & 8) != 0) {
            z2 = barcodeArInfoAnnotationDataHolder.f3550d;
        }
        if ((i3 & 16) != 0) {
            i2 = barcodeArInfoAnnotationDataHolder.f3551e;
        }
        if ((i3 & 32) != 0) {
            z3 = barcodeArInfoAnnotationDataHolder.f3552f;
        }
        if ((i3 & 64) != 0) {
            function0 = barcodeArInfoAnnotationDataHolder.f3553g;
        }
        Function0 annotationTapped = function0;
        barcodeArInfoAnnotationDataHolder.getClass();
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(annotationTapped, "annotationTapped");
        boolean z4 = z3;
        int i4 = i2;
        BarcodeArInfoAnnotationAnchor barcodeArInfoAnnotationAnchor = anchor;
        return new BarcodeArInfoAnnotationDataHolder(str, width, barcodeArInfoAnnotationAnchor, z2, i4, z4, annotationTapped);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeArInfoAnnotationDataHolder)) {
            return false;
        }
        BarcodeArInfoAnnotationDataHolder barcodeArInfoAnnotationDataHolder = (BarcodeArInfoAnnotationDataHolder) obj;
        return Intrinsics.areEqual(this.f3547a, barcodeArInfoAnnotationDataHolder.f3547a) && this.f3548b == barcodeArInfoAnnotationDataHolder.f3548b && this.f3549c == barcodeArInfoAnnotationDataHolder.f3549c && this.f3550d == barcodeArInfoAnnotationDataHolder.f3550d && this.f3551e == barcodeArInfoAnnotationDataHolder.f3551e && this.f3552f == barcodeArInfoAnnotationDataHolder.f3552f && Intrinsics.areEqual(this.f3553g, barcodeArInfoAnnotationDataHolder.f3553g);
    }

    public final int hashCode() {
        String str = this.f3547a;
        return this.f3553g.hashCode() + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.f3551e, J$$ExternalSyntheticOutline0.m((this.f3549c.hashCode() + ((this.f3548b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31, 31, this.f3550d), 31), 31, this.f3552f);
    }

    public final String toString() {
        return "BarcodeArInfoAnnotationDataHolder(barcodeData=" + this.f3547a + ", width=" + this.f3548b + ", anchor=" + this.f3549c + ", hasTip=" + this.f3550d + ", tipColor=" + this.f3551e + ", isEntireAnnotationTappable=" + this.f3552f + ", annotationTapped=" + this.f3553g + ')';
    }
}
