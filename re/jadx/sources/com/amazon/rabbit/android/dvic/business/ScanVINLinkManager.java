package com.amazon.rabbit.android.dvic.business;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DriverToVehicleLinkManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/ScanVINLinkManager;", "", "validateInputVINFormat", "", "vin", "", "getValidVINLengthRange", "Lkotlin/ranges/IntRange;", "persistScannedEncodedKey", "", "encodedKey", "persistLegacyD2VData", "generateD2VMessagePayload", "Lcom/amazon/rabbit/android/dvic/business/D2VRecord;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ScanVINLinkManager {
    D2VRecord generateD2VMessagePayload();

    IntRange getValidVINLengthRange();

    void persistLegacyD2VData(String vin);

    void persistScannedEncodedKey(String encodedKey);

    boolean validateInputVINFormat(String vin);
}
