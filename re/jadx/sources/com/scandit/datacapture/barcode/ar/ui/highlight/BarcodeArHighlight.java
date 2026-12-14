package com.scandit.datacapture.barcode.ar.ui.highlight;

import android.view.View;
import androidx.annotation.UiThread;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;

/* JADX INFO: loaded from: classes19.dex */
public interface BarcodeArHighlight {
    @UiThread
    View createView();

    @UiThread
    void update(View view, Quadrilateral quadrilateral);
}
