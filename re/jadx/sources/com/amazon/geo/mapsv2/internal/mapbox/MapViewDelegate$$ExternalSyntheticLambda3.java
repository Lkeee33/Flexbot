package com.amazon.geo.mapsv2.internal.mapbox;

import android.view.View;
import com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator.C2991y;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewDelegate$$ExternalSyntheticLambda3 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewDelegate$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i10) {
            case 0:
                MapViewDelegate.configureOnMapButtonsLayout$lambda$1((MapViewDelegate) obj, view, i2, i3, i4, i5, i6, i7, i8, i9);
                break;
            default:
                C2991y.a((C2991y) obj, view, i2, i3, i4, i5, i6, i7, i8, i9);
                break;
        }
    }
}
