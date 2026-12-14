package com.amazon.rabbit.android.scanner.util;

import androidx.annotation.VisibleForTesting;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.scandit.datacapture.barcode.data.Barcode;
import com.scandit.datacapture.barcode.data.Symbology;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: CodabarBarcodeNormalizer.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J'\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tH\u0001¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/scanner/util/CodabarBarcodeNormalizer;", "", "<init>", "()V", "stripGuardCharacters", "", OptionalModuleUtils.BARCODE, "Lcom/scandit/datacapture/barcode/data/Barcode;", "symbology", "Lcom/scandit/datacapture/barcode/data/Symbology;", "data", "expectedSymbology", "stripGuardCharacters$RabbitAndroidScanner_release", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodabarBarcodeNormalizer {
    @Inject
    public CodabarBarcodeNormalizer() {
    }

    public final String stripGuardCharacters(Barcode barcode) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        String strDataOrRawDecoded = BarcodeDataExtractorKt.dataOrRawDecoded(barcode);
        return strDataOrRawDecoded.length() == 0 ? "" : stripGuardCharacters$RabbitAndroidScanner_release(barcode.getSymbology(), strDataOrRawDecoded, Symbology.CODABAR);
    }

    @VisibleForTesting
    public final String stripGuardCharacters$RabbitAndroidScanner_release(Symbology symbology, String data, Symbology expectedSymbology) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(expectedSymbology, "expectedSymbology");
        if (symbology != expectedSymbology || !new Regex("^[A-D][0-9+$:\\-/.]*[A-D]$").matches(data) || data.length() <= 1) {
            return data;
        }
        String strSubstring = data.substring(1, data.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
