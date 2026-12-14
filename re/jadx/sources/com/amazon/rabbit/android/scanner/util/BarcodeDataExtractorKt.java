package com.amazon.rabbit.android.scanner.util;

import com.amazon.rabbit.android.log.RLog;
import com.scandit.datacapture.barcode.data.Barcode;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: BarcodeDataExtractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"dataOrRawDecoded", "", "Lcom/scandit/datacapture/barcode/data/Barcode;", "RabbitAndroidScanner_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BarcodeDataExtractorKt {
    public static final String dataOrRawDecoded(Barcode barcode) {
        String strDecodeToString;
        if (barcode == null) {
            RLog.e("Void", "dataOrRawDecoded called on null Barcode", (Throwable) null);
            return "";
        }
        String data = barcode.getData();
        if (data != null) {
            return data;
        }
        byte[] rawData = barcode.getRawData();
        if (rawData == null || (strDecodeToString = StringsKt__StringsJVMKt.decodeToString(rawData)) == null) {
            strDecodeToString = null;
        } else {
            RLog.w("Barcode", "Barcode data was null, fell back to rawData decoding", (Throwable) null);
        }
        if (strDecodeToString != null) {
            return strDecodeToString;
        }
        RLog.e("Barcode", "Both barcode data and rawData are null", (Throwable) null);
        return "";
    }
}
