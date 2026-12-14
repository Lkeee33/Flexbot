package com.bugsnag.reactnative.performance;

import android.annotation.SuppressLint;
import com.bugsnag.android.performance.internal.Attributes;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes27.dex */
@SuppressLint({"RestrictedApi"})
public class ReactNativeSpanAttributes {
    private static final long[] EMPTY_ARRAY = new long[0];

    /* JADX INFO: renamed from: com.bugsnag.reactnative.performance.ReactNativeSpanAttributes$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$facebook$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Array.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private ReactNativeSpanAttributes() {
    }

    public static double[] getDoubleArray(ReadableArray readableArray) {
        int size = readableArray.size();
        double[] dArr = new double[size];
        for (int i2 = 0; i2 < size; i2++) {
            dArr[i2] = readableArray.getDouble(i2);
        }
        return dArr;
    }

    public static long[] getLongArray(ReadableArray readableArray) {
        int size = readableArray.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            double d2 = readableArray.getDouble(i2);
            if (d2 % 1.0d != 0.0d) {
                return null;
            }
            jArr[i2] = (long) d2;
        }
        return jArr;
    }

    public static String[] getStringArray(ReadableArray readableArray) {
        int size = readableArray.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = readableArray.getString(i2);
        }
        return strArr;
    }

    private static void setAttribute(Attributes attributes, String str, double d2) {
        if (d2 % 1.0d == 0.0d) {
            attributes.set((long) d2, str);
        } else {
            attributes.set(str, d2);
        }
    }

    private static void setAttribute(Attributes attributes, String str, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        if (readableArray.size() == 0) {
            attributes.set(str, EMPTY_ARRAY);
            return;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(0).ordinal()];
        if (i2 == 1) {
            setStringArrayAttribute(attributes, str, readableArray);
        } else {
            if (i2 != 3) {
                return;
            }
            setNumberArrayAttribute(attributes, str, readableArray);
        }
    }

    private static void setAttribute(Attributes attributes, String str, String str2) {
        attributes.set(str, str2);
    }

    private static void setAttribute(Attributes attributes, String str, boolean z2) {
        attributes.set(str, z2);
    }

    public static void setAttributesFromReadableMap(Attributes attributes, ReadableMap readableMap) {
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            int i2 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableMap.getType(strNextKey).ordinal()];
            if (i2 == 1) {
                setAttribute(attributes, strNextKey, readableMap.getString(strNextKey));
            } else if (i2 == 2) {
                setAttribute(attributes, strNextKey, readableMap.getBoolean(strNextKey));
            } else if (i2 == 3) {
                setAttribute(attributes, strNextKey, readableMap.getDouble(strNextKey));
            } else if (i2 == 4) {
                setAttribute(attributes, strNextKey, readableMap.getArray(strNextKey));
            }
        }
    }

    private static void setNumberArrayAttribute(Attributes attributes, String str, ReadableArray readableArray) {
        long[] longArray = getLongArray(readableArray);
        if (longArray != null) {
            attributes.set(str, longArray);
        } else {
            attributes.set(str, getDoubleArray(readableArray));
        }
    }

    private static void setStringArrayAttribute(Attributes attributes, String name, ReadableArray readableArray) {
        String[] stringArray = getStringArray(readableArray);
        LinkedHashMap linkedHashMap = attributes.content;
        Intrinsics.checkNotNullParameter(name, "name");
        if (stringArray != null) {
            linkedHashMap.put(name, stringArray);
        } else {
            linkedHashMap.remove(name);
        }
    }

    public static Object transformArray(ReadableArray readableArray) {
        if (readableArray.size() == 0) {
            return EMPTY_ARRAY;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(0).ordinal()];
        if (i2 == 1) {
            return getStringArray(readableArray);
        }
        if (i2 != 3) {
            return EMPTY_ARRAY;
        }
        long[] longArray = getLongArray(readableArray);
        return longArray == null ? getDoubleArray(readableArray) : longArray;
    }
}
