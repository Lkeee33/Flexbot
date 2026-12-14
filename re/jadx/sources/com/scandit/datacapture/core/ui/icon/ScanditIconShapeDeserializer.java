package com.scandit.datacapture.core.ui.icon;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/core/ui/icon/ScanditIconShapeDeserializer;", "", "", "json", "Lcom/scandit/datacapture/core/ui/icon/ScanditIconShape;", "fromJson", "(Ljava/lang/String;)Lcom/scandit/datacapture/core/ui/icon/ScanditIconShape;", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class ScanditIconShapeDeserializer {
    public static final ScanditIconShapeDeserializer INSTANCE = new ScanditIconShapeDeserializer();

    private ScanditIconShapeDeserializer() {
    }

    @JvmStatic
    public static final ScanditIconShape fromJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (Intrinsics.areEqual(json, "circle")) {
            return ScanditIconShape.CIRCLE;
        }
        if (Intrinsics.areEqual(json, "square")) {
            return ScanditIconShape.SQUARE;
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("No match found for ", json));
    }
}
