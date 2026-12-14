package com.citibox.ble.data.factories;

import com.citibox.ble.data.datasources.scan.ScannerDataSource;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: BleScannerFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/citibox/ble/data/factories/BleScannerFactory;", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/citibox/ble/data/datasources/scan/ScannerDataSource;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface BleScannerFactory {
    ScannerDataSource build();
}
