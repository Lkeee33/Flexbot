package com.scandit.datacapture.barcode.ar.ui.annotations;

import a.J$$ExternalSyntheticOutline0;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationBodyComponent;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArBodyElementRowDataHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeArInfoAnnotationBodyComponent f3506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BarcodeArInfoAnnotationWidthPreset f3508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f3509d;

    public BarcodeArBodyElementRowDataHolder(BarcodeArInfoAnnotationBodyComponent bodyElement, boolean z2, BarcodeArInfoAnnotationWidthPreset width, Function1<? super Boolean, Unit> iconTapped) {
        Intrinsics.checkNotNullParameter(bodyElement, "bodyElement");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(iconTapped, "iconTapped");
        this.f3506a = bodyElement;
        this.f3507b = z2;
        this.f3508c = width;
        this.f3509d = iconTapped;
    }

    public static BarcodeArBodyElementRowDataHolder copy$default(BarcodeArBodyElementRowDataHolder barcodeArBodyElementRowDataHolder, BarcodeArInfoAnnotationBodyComponent bodyElement, boolean z2, BarcodeArInfoAnnotationWidthPreset width, Function1 iconTapped, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bodyElement = barcodeArBodyElementRowDataHolder.f3506a;
        }
        if ((i2 & 2) != 0) {
            z2 = barcodeArBodyElementRowDataHolder.f3507b;
        }
        if ((i2 & 4) != 0) {
            width = barcodeArBodyElementRowDataHolder.f3508c;
        }
        if ((i2 & 8) != 0) {
            iconTapped = barcodeArBodyElementRowDataHolder.f3509d;
        }
        barcodeArBodyElementRowDataHolder.getClass();
        Intrinsics.checkNotNullParameter(bodyElement, "bodyElement");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(iconTapped, "iconTapped");
        return new BarcodeArBodyElementRowDataHolder(bodyElement, z2, width, iconTapped);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeArBodyElementRowDataHolder)) {
            return false;
        }
        BarcodeArBodyElementRowDataHolder barcodeArBodyElementRowDataHolder = (BarcodeArBodyElementRowDataHolder) obj;
        return Intrinsics.areEqual(this.f3506a, barcodeArBodyElementRowDataHolder.f3506a) && this.f3507b == barcodeArBodyElementRowDataHolder.f3507b && this.f3508c == barcodeArBodyElementRowDataHolder.f3508c && Intrinsics.areEqual(this.f3509d, barcodeArBodyElementRowDataHolder.f3509d);
    }

    public final int hashCode() {
        return this.f3509d.hashCode() + ((this.f3508c.hashCode() + J$$ExternalSyntheticOutline0.m(this.f3506a.hashCode() * 31, 31, this.f3507b)) * 31);
    }

    public final String toString() {
        return "BarcodeArBodyElementRowDataHolder(bodyElement=" + this.f3506a + ", isEntireAnnotationTappable=" + this.f3507b + ", width=" + this.f3508c + ", iconTapped=" + this.f3509d + ')';
    }
}
