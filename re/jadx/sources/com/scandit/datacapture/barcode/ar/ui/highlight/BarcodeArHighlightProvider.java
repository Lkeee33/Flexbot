package com.scandit.datacapture.barcode.ar.ui.highlight;

import android.content.Context;
import androidx.annotation.UiThread;
import com.scandit.datacapture.barcode.data.Barcode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes19.dex */
public interface BarcodeArHighlightProvider {
    public static final Companion Companion = Companion.f3662a;

    public interface Callback {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/barcode/ar/ui/highlight/BarcodeArHighlightProvider$Companion;", "", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f3662a = new Companion();

        private Companion() {
        }
    }

    @UiThread
    void highlightForBarcode(Context context, Barcode barcode, Callback callback);
}
