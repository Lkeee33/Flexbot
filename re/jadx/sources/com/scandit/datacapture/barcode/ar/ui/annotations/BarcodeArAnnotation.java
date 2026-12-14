package com.scandit.datacapture.barcode.ar.ui.annotations;

import android.view.View;
import androidx.annotation.UiThread;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;

/* JADX INFO: loaded from: classes19.dex */
public interface BarcodeArAnnotation {
    @UiThread
    View createView();

    BarcodeArAnnotationTrigger getAnnotationTrigger();

    @UiThread
    void update(Quadrilateral quadrilateral, Quadrilateral quadrilateral2, View view);
}
