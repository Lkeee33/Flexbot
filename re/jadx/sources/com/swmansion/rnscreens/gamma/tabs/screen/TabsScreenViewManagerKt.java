package com.swmansion.rnscreens.gamma.tabs.screen;

import android.graphics.Color;
import android.util.Log;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: TabsScreenViewManager.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TabsScreenViewManagerKt {

    /* JADX INFO: compiled from: TabsScreenViewManager.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean getOptionalBoolean(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Boolean) {
            return Boolean.valueOf(readableMap.getBoolean(str));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer getOptionalColor(ReadableMap readableMap, String str) {
        String string;
        if (readableMap.hasKey(str) && !readableMap.isNull(str)) {
            try {
                int i2 = WhenMappings.$EnumSwitchMapping$0[readableMap.getType(str).ordinal()];
                if (i2 == 1) {
                    return Integer.valueOf(readableMap.getInt(str));
                }
                if (i2 == 2 && (string = readableMap.getString(str)) != null) {
                    return Integer.valueOf(Color.parseColor(string));
                }
                return null;
            } catch (Exception e2) {
                Log.w(TabsScreenViewManager.TAG, "[RNScreens] Could not parse color for key '" + str + "': " + e2.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float getOptionalFloat(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.Number) {
            return Float.valueOf((float) readableMap.getDouble(str));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getOptionalString(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str) && !readableMap.isNull(str) && readableMap.getType(str) == ReadableType.String) {
            return readableMap.getString(str);
        }
        return null;
    }
}
