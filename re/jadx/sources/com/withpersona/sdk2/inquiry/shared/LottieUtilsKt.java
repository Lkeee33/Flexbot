package com.withpersona.sdk2.inquiry.shared;

import android.graphics.Color;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.facebook.common.callercontext.ContextChain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: LottieUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LottieUtilsKt {
    private static final double COLOR_TOLERANCE_DELTA = 0.01d;

    private static final boolean isAboutEqual(double d2, double d3) {
        return d2 < d3 + 0.01d && d2 > d3 - 0.01d;
    }

    private static final boolean isColorArray(JSONArray jSONArray) {
        if (jSONArray.length() != 3) {
            return false;
        }
        return isColorSubArray(jSONArray, 0);
    }

    private static final boolean isColorSubArray(JSONArray jSONArray, int i2) {
        int i3 = i2 + 3;
        if (i3 > jSONArray.length()) {
            return false;
        }
        while (i2 < i3) {
            double dOptDouble = jSONArray.optDouble(i2, Double.NaN);
            if (Double.isNaN(dOptDouble) || dOptDouble < 0.0d || dOptDouble > 1.0d) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static final void replaceColorInPlace(JSONArray jSONArray, int i2, List<ColorMapping> list) {
        Object next;
        if (i2 + 3 > jSONArray.length()) {
            return;
        }
        double d2 = jSONArray.getDouble(i2);
        int i3 = i2 + 1;
        double d3 = jSONArray.getDouble(i3);
        int i4 = i2 + 2;
        double d4 = jSONArray.getDouble(i4);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ColorMapping colorMapping = (ColorMapping) next;
            if (isAboutEqual(d2, colorMapping.srcR) && isAboutEqual(d3, colorMapping.srcG) && isAboutEqual(d4, colorMapping.srcB)) {
                break;
            }
        }
        ColorMapping colorMapping2 = (ColorMapping) next;
        if (colorMapping2 == null) {
            return;
        }
        jSONArray.put(i2, colorMapping2.destR);
        jSONArray.put(i3, colorMapping2.destG);
        jSONArray.put(i4, colorMapping2.destB);
    }

    public static /* synthetic */ void replaceColorInPlace$default(JSONArray jSONArray, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        replaceColorInPlace(jSONArray, i2, list);
    }

    private static final void replaceColorsInArray(JSONArray jSONArray, List<ColorMapping> list) {
        if (isColorArray(jSONArray)) {
            replaceColorInPlace$default(jSONArray, 0, list, 1, null);
            return;
        }
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            if (obj instanceof JSONObject) {
                replaceColorsInObject((JSONObject) obj, list);
            } else if (obj instanceof JSONArray) {
                replaceColorsInArray((JSONArray) obj, list);
            }
        }
    }

    private static final void replaceColorsInGradientData(JSONArray jSONArray, int i2, List<ColorMapping> list) {
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (i3 * 4) + 1;
            if (isColorSubArray(jSONArray, i4)) {
                replaceColorInPlace(jSONArray, i4, list);
            }
        }
    }

    private static final void replaceColorsInObject(JSONObject jSONObject, List<ColorMapping> list) {
        if (Intrinsics.areEqual(jSONObject.optString("ty"), "gf")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WeightUnit.GRAMS);
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            replaceGradientColors(jSONObjectOptJSONObject, list);
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            Object obj = jSONObject.get(itKeys.next());
            if (obj instanceof JSONObject) {
                replaceColorsInObject((JSONObject) obj, list);
            } else if (obj instanceof JSONArray) {
                replaceColorsInArray((JSONArray) obj, list);
            }
        }
    }

    private static final void replaceGradientColors(JSONObject jSONObject, List<ColorMapping> list) {
        int iOptInt = jSONObject.optInt(ContextChain.TAG_PRODUCT, 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("k");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        if (jSONObjectOptJSONObject.optInt("a", 0) == 0) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("k");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            replaceColorsInGradientData(jSONArrayOptJSONArray, iOptInt, list);
            return;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("k");
        if (jSONArrayOptJSONArray2 == null) {
            return;
        }
        int length = jSONArrayOptJSONArray2.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
            if (jSONObjectOptJSONObject2 != null) {
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("s");
                if (jSONArrayOptJSONArray3 != null) {
                    replaceColorsInGradientData(jSONArrayOptJSONArray3, iOptInt, list);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("e");
                if (jSONArrayOptJSONArray4 != null) {
                    replaceColorsInGradientData(jSONArrayOptJSONArray4, iOptInt, list);
                }
            }
        }
    }

    public static final String replaceLottieColors(String json, Map<Integer, Integer> colorMap) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(colorMap, "colorMap");
        if (colorMap.isEmpty()) {
            return json;
        }
        ArrayList arrayList = new ArrayList(colorMap.size());
        for (Map.Entry<Integer, Integer> entry : colorMap.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            arrayList.add(new ColorMapping(((double) Color.red(iIntValue)) / 255.0d, ((double) Color.green(iIntValue)) / 255.0d, ((double) Color.blue(iIntValue)) / 255.0d, ((double) Color.red(iIntValue2)) / 255.0d, ((double) Color.green(iIntValue2)) / 255.0d, ((double) Color.blue(iIntValue2)) / 255.0d));
        }
        JSONObject jSONObject = new JSONObject(json);
        replaceColorsInObject(jSONObject, arrayList);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
