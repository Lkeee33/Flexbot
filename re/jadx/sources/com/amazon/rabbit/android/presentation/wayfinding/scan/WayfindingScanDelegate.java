package com.amazon.rabbit.android.presentation.wayfinding.scan;

import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import com.amazon.rabbit.android.onroad.core.securedelivery.DeliveryMethod;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: WayfindingScanBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&JR\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u001cH&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/scan/WayfindingScanDelegate;", "", "launchManualBarcodeEntry", "", "scannedBarcodes", "", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "launchReportPackagesMissing", "unscannedBarcodes", "launchUnscanPackages", "scannedTrIds", "getStopKeysAndSubstopKeys", "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "skipToNextStop", "finishScanning", "scannedSubstopIds", "deliveryMethod", "Lcom/amazon/rabbit/android/onroad/core/securedelivery/DeliveryMethod;", "shouldSkipSelection", "", "autoSelectedReason", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "subtopsToAllTrs", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WayfindingScanDelegate {
    void finishScanning(Set<String> scannedSubstopIds, DeliveryMethod deliveryMethod, boolean shouldSkipSelection, DeliveryOption autoSelectedReason, Stop stop, Map<String, ? extends List<TransportRequest>> subtopsToAllTrs);

    StopKeysAndSubstopKeys getStopKeysAndSubstopKeys();

    void launchManualBarcodeEntry(Set<String> scannedBarcodes, List<TransportRequest> transportRequests);

    void launchReportPackagesMissing(Set<String> unscannedBarcodes);

    void launchUnscanPackages(Set<String> scannedTrIds);

    void skipToNextStop();
}
