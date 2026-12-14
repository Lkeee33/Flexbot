package com.amazon.rabbit.android.onroad.core.scan;

import com.amazon.rabbit.android.log.RLog;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DHLBarcodeFormatUtil.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scan/DHLBarcodeFormatUtil;", "", "<init>", "()V", "DHL_BARCODE_KEY_CIDS", "", "DHL_BARCODE_KEY_PKEY", "shouldIgnoreBarcode", "", OptionalModuleUtils.BARCODE, "isDHLQRCode", "extractContainerIdFromDHLBarcode", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DHLBarcodeFormatUtil {
    private static final String DHL_BARCODE_KEY_CIDS = "cids";
    private static final String DHL_BARCODE_KEY_PKEY = "pkey";
    public static final DHLBarcodeFormatUtil INSTANCE = new DHLBarcodeFormatUtil();

    private DHLBarcodeFormatUtil() {
    }

    @JvmStatic
    public static final String extractContainerIdFromDHLBarcode(String barcode) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        try {
            String string = new JSONObject(barcode).getJSONObject(DHL_BARCODE_KEY_CIDS).getString(DHL_BARCODE_KEY_PKEY);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException unused) {
            RLog.w("DHLBarcodeFormatUtil", "Attempted to extract container ID from invalid JSON. Returning scanned barcode.", (Throwable) null);
            return barcode;
        }
    }

    @JvmStatic
    public static final boolean isDHLQRCode(String barcode) {
        try {
            JSONObject jSONObject = new JSONObject(barcode);
            return jSONObject.has(DHL_BARCODE_KEY_CIDS) && jSONObject.getJSONObject(DHL_BARCODE_KEY_CIDS).has(DHL_BARCODE_KEY_PKEY);
        } catch (JSONException unused) {
        }
    }

    @JvmStatic
    public static final boolean shouldIgnoreBarcode(String barcode) {
        return isDHLQRCode(barcode);
    }
}
