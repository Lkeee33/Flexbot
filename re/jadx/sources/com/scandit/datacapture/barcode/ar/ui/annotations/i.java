package com.scandit.datacapture.barcode.ar.ui.annotations;

import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationBodyComponent;
import com.scandit.datacapture.barcode.ar.ui.annotations.info.BarcodeArInfoAnnotationWidthPreset;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class i extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BarcodeArInfoAnnotation f3566a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BarcodeArInfoAnnotation barcodeArInfoAnnotation) {
        super(0);
        this.f3566a = barcodeArInfoAnnotation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BarcodeArInfoAnnotation barcodeArInfoAnnotation = this.f3566a;
        int backgroundColor = barcodeArInfoAnnotation.getBackgroundColor();
        BarcodeArInfoAnnotationWidthPreset width = barcodeArInfoAnnotation.getWidth();
        int i2 = 0;
        List<? extends BarcodeArInfoAnnotationBodyComponent> value = barcodeArInfoAnnotation.f3527g.getValue(barcodeArInfoAnnotation, BarcodeArInfoAnnotation.f3520s[0]);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        for (Object obj : value) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BarcodeArInfoAnnotationBodyComponent barcodeArInfoAnnotationBodyComponent = (BarcodeArInfoAnnotationBodyComponent) obj;
            arrayList.add(new BarcodeArBodyElementRowDataHolder(barcodeArInfoAnnotationBodyComponent, barcodeArInfoAnnotation.isEntireAnnotationTappable(), barcodeArInfoAnnotation.getWidth(), new h(i2, barcodeArInfoAnnotation, barcodeArInfoAnnotationBodyComponent)));
            i2 = i3;
        }
        return new BarcodeArBodyElementDataHolder(backgroundColor, width, arrayList);
    }
}
