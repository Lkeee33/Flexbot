package com.scandit.datacapture.barcode.ar.ui.annotations;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import android.graphics.Typeface;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset;
import com.scandit.datacapture.core.ui.icon.ScanditIcon;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeArHeaderFooterElementDataHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScanditIcon f3511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Typeface f3513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BarcodeArInfoAnnotationWidthPreset f3517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f3519j;

    public BarcodeArHeaderFooterElementDataHolder(int i2, ScanditIcon scanditIcon, String str, Typeface typeface, float f2, int i3, boolean z2, BarcodeArInfoAnnotationWidthPreset width, boolean z3, Function0<Unit> elementTapped) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(elementTapped, "elementTapped");
        this.f3510a = i2;
        this.f3511b = scanditIcon;
        this.f3512c = str;
        this.f3513d = typeface;
        this.f3514e = f2;
        this.f3515f = i3;
        this.f3516g = z2;
        this.f3517h = width;
        this.f3518i = z3;
        this.f3519j = elementTapped;
    }

    public static BarcodeArHeaderFooterElementDataHolder copy$default(BarcodeArHeaderFooterElementDataHolder barcodeArHeaderFooterElementDataHolder, int i2, ScanditIcon scanditIcon, String str, Typeface typeface, float f2, int i3, boolean z2, BarcodeArInfoAnnotationWidthPreset width, boolean z3, Function0 function0, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = barcodeArHeaderFooterElementDataHolder.f3510a;
        }
        if ((i4 & 2) != 0) {
            scanditIcon = barcodeArHeaderFooterElementDataHolder.f3511b;
        }
        if ((i4 & 4) != 0) {
            str = barcodeArHeaderFooterElementDataHolder.f3512c;
        }
        if ((i4 & 8) != 0) {
            typeface = barcodeArHeaderFooterElementDataHolder.f3513d;
        }
        if ((i4 & 16) != 0) {
            f2 = barcodeArHeaderFooterElementDataHolder.f3514e;
        }
        if ((i4 & 32) != 0) {
            i3 = barcodeArHeaderFooterElementDataHolder.f3515f;
        }
        if ((i4 & 64) != 0) {
            z2 = barcodeArHeaderFooterElementDataHolder.f3516g;
        }
        if ((i4 & 128) != 0) {
            width = barcodeArHeaderFooterElementDataHolder.f3517h;
        }
        if ((i4 & 256) != 0) {
            z3 = barcodeArHeaderFooterElementDataHolder.f3518i;
        }
        if ((i4 & 512) != 0) {
            function0 = barcodeArHeaderFooterElementDataHolder.f3519j;
        }
        Function0 elementTapped = function0;
        barcodeArHeaderFooterElementDataHolder.getClass();
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(elementTapped, "elementTapped");
        BarcodeArInfoAnnotationWidthPreset barcodeArInfoAnnotationWidthPreset = width;
        int i5 = i3;
        boolean z4 = z3;
        boolean z5 = z2;
        float f3 = f2;
        String str2 = str;
        return new BarcodeArHeaderFooterElementDataHolder(i2, scanditIcon, str2, typeface, f3, i5, z5, barcodeArInfoAnnotationWidthPreset, z4, elementTapped);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeArHeaderFooterElementDataHolder)) {
            return false;
        }
        BarcodeArHeaderFooterElementDataHolder barcodeArHeaderFooterElementDataHolder = (BarcodeArHeaderFooterElementDataHolder) obj;
        return this.f3510a == barcodeArHeaderFooterElementDataHolder.f3510a && Intrinsics.areEqual(this.f3511b, barcodeArHeaderFooterElementDataHolder.f3511b) && Intrinsics.areEqual(this.f3512c, barcodeArHeaderFooterElementDataHolder.f3512c) && Intrinsics.areEqual(this.f3513d, barcodeArHeaderFooterElementDataHolder.f3513d) && Float.compare(this.f3514e, barcodeArHeaderFooterElementDataHolder.f3514e) == 0 && this.f3515f == barcodeArHeaderFooterElementDataHolder.f3515f && this.f3516g == barcodeArHeaderFooterElementDataHolder.f3516g && this.f3517h == barcodeArHeaderFooterElementDataHolder.f3517h && this.f3518i == barcodeArHeaderFooterElementDataHolder.f3518i && Intrinsics.areEqual(this.f3519j, barcodeArHeaderFooterElementDataHolder.f3519j);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f3510a) * 31;
        ScanditIcon scanditIcon = this.f3511b;
        int iHashCode2 = (iHashCode + (scanditIcon == null ? 0 : scanditIcon.hashCode())) * 31;
        String str = this.f3512c;
        return this.f3519j.hashCode() + J$$ExternalSyntheticOutline0.m((this.f3517h.hashCode() + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.f3515f, MetricSchema$$ExternalSyntheticOutline1.m(this.f3514e, (this.f3513d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31), 31), 31, this.f3516g)) * 31, 31, this.f3518i);
    }

    public final String toString() {
        return "BarcodeArHeaderFooterElementDataHolder(backgroundColor=" + this.f3510a + ", icon=" + this.f3511b + ", text=" + this.f3512c + ", typeface=" + this.f3513d + ", textSize=" + this.f3514e + ", textColor=" + this.f3515f + ", isEntireAnnotationTappable=" + this.f3516g + ", width=" + this.f3517h + ", isHeader=" + this.f3518i + ", elementTapped=" + this.f3519j + ')';
    }
}
