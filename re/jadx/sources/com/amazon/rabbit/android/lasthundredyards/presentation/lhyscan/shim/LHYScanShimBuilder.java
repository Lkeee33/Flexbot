package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.shim;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.amazon.rabbit.android.lasthundredyards.R;
import com.amazon.rabbit.android.presentation.scan.FullScreenScanFragment;
import com.amazon.rabbit.android.scanner.ScannerViewFactory;
import com.amazon.rabbit.android.scanner.scannerview.ScannerContract;
import com.amazon.rabbit.brics.ViewBuilder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LHYScanShimBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J(\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/shim/LHYScanShimBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Landroid/view/ViewGroup;", "scannerViewFactory", "Lcom/amazon/rabbit/android/scanner/ScannerViewFactory;", "<init>", "(Lcom/amazon/rabbit/android/scanner/ScannerViewFactory;)V", "onCreateView", "context", "Landroid/content/Context;", "parent", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/shim/LHYScanShimRouter;", "scannerContract", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerContract;", FullScreenScanFragment.OVERLAY_TEXT, "", "allScanned", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LHYScanShimBuilder implements ViewBuilder<ViewGroup> {
    private final ScannerViewFactory scannerViewFactory;

    @Inject
    public LHYScanShimBuilder(ScannerViewFactory scannerViewFactory) {
        Intrinsics.checkNotNullParameter(scannerViewFactory, "scannerViewFactory");
        this.scannerViewFactory = scannerViewFactory;
    }

    public static /* synthetic */ LHYScanShimRouter build$default(LHYScanShimBuilder lHYScanShimBuilder, ScannerContract scannerContract, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scannerContract = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return lHYScanShimBuilder.build(scannerContract, str, z2);
    }

    public final LHYScanShimRouter build(ScannerContract scannerContract, String overlayText, boolean allScanned) {
        return new LHYScanShimRouter(this, this.scannerViewFactory, scannerContract, overlayText, allScanned);
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public ViewGroup onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.lhy_scan_shim_scanner_container);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        return frameLayout;
    }
}
