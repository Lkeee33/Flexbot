package com.amazon.rabbit.android.onroad.core.scanpackages;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScanPackagesDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J$\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\f\u001a\u00020\u0005H&J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u0005H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanPackagesDelegate;", "", "updatePrimaryButton", "", "text", "", "buttonState", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ButtonState;", "updateScanStatus", "key", "status", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus;", "workflowKey", "getScanStatus", "getAllScannedValues", "", "getAllExtraHaulPickupAwareValues", "", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$EXTRA_HAUL_PICKUP_AWARE;", "refreshPackageTree", "launchChildScanningGuidance", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanPackagesDelegate {

    /* JADX INFO: compiled from: ScanPackagesDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ ScanStatus getScanStatus$default(ScanPackagesDelegate scanPackagesDelegate, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getScanStatus");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return scanPackagesDelegate.getScanStatus(str, str2);
    }

    static /* synthetic */ void updatePrimaryButton$default(ScanPackagesDelegate scanPackagesDelegate, String str, ButtonState buttonState, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePrimaryButton");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        scanPackagesDelegate.updatePrimaryButton(str, buttonState);
    }

    static /* synthetic */ void updateScanStatus$default(ScanPackagesDelegate scanPackagesDelegate, String str, ScanStatus scanStatus, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateScanStatus");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        scanPackagesDelegate.updateScanStatus(str, scanStatus, str2);
    }

    Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> getAllExtraHaulPickupAwareValues(String workflowKey);

    List<String> getAllScannedValues(String workflowKey);

    ScanStatus getScanStatus(String key, String workflowKey);

    void launchChildScanningGuidance();

    void refreshPackageTree();

    void updatePrimaryButton(String text, ButtonState buttonState);

    void updateScanStatus(String key, ScanStatus status, String workflowKey);
}
