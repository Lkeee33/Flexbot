package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.amazon.geostudiogam.model.AttributeSummary$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/barcode/internal/sdk/count/ui/mapeditor/components/MapEditorUtils;", "", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class MapEditorUtils {
    public static final MapEditorUtils INSTANCE = new MapEditorUtils();

    private MapEditorUtils() {
    }

    public static String ellipsizeTextIfTooLong(int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt__StringsKt.trim((CharSequence) text).toString();
        if (string.length() <= i2) {
            return text;
        }
        return "••" + StringsKt__StringsKt.trim((CharSequence) StringsKt___StringsKt.takeLast(string, i2)).toString();
    }

    public static int uiElementColorOnBackground(@ColorInt int i2) {
        return AttributeSummary$$ExternalSyntheticOutline0.m((double) Color.blue(i2), 0.114d, (((double) Color.green(i2)) * 0.587d) + (((double) Color.red(i2)) * 0.299d), 255.0d) < 0.5d ? BinsView.UI_ELEMENT_ON_DARK_COLOR : BinsView.UI_ELEMENT_ON_LIGHT_COLOR;
    }
}
