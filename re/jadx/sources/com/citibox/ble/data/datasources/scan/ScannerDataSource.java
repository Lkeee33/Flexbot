package com.citibox.ble.data.datasources.scan;

import com.citibox.ble.models.ScanData;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ScannerDataSource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/citibox/ble/data/datasources/scan/ScannerDataSource;", "", "scan", "Lkotlinx/coroutines/flow/Flow;", "Lcom/citibox/ble/models/ScanData;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ScannerDataSource {
    Flow<ScanData> scan();
}
