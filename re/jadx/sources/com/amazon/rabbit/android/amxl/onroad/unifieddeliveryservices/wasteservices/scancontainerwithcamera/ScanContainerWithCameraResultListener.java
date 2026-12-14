package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastereturntostation.WADMGetMinimalContainerResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraResultListener;", "", "onScanContainerComplete", "", "scannedContainer", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "onHelpOptionClicked", "tag", "", "onSwitchToManualEntry", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanContainerWithCameraResultListener {
    void onHelpOptionClicked(String tag);

    void onScanContainerComplete(WADMGetMinimalContainerResponse scannedContainer);

    void onSwitchToManualEntry();
}
