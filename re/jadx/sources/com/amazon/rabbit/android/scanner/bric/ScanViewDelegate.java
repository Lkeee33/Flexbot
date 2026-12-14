package com.amazon.rabbit.android.scanner.bric;

import com.amazon.rabbit.android.data.scan.ScanOverlay;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScanRouter.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanViewDelegate;", "", "updateOverlay", "", "overlay", "Lcom/amazon/rabbit/android/data/scan/ScanOverlay;", "Lcom/amazon/rabbit/android/scanner/bric/ScanOverlay;", "provideFeedback", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "pauseScanning", "", "clearFeedback", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanViewDelegate {

    /* JADX INFO: compiled from: ScanRouter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void provideFeedback$default(ScanViewDelegate scanViewDelegate, ScanFeedback scanFeedback, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: provideFeedback");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        scanViewDelegate.provideFeedback(scanFeedback, z2);
    }

    void clearFeedback();

    void provideFeedback(ScanFeedback scanFeedback, boolean pauseScanning);

    void updateOverlay(ScanOverlay overlay);
}
