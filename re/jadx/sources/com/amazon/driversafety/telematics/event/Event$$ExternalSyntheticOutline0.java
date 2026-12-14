package com.amazon.driversafety.telematics.event;

import android.os.Bundle;
import com.amazon.majixplatform.metrics.MapsAnalyticsEvent;
import com.amazon.mapsmetrics.keys.EventAttributes;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class Event$$ExternalSyntheticOutline0 {
    public static Bundle m(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        bundle.putString(str3, str4);
        return bundle;
    }

    public static MapsAnalyticsEvent m(EventAttributes eventAttributes, String str, MapsAnalyticsEvent mapsAnalyticsEvent, String str2) {
        String string = eventAttributes.toString();
        Intrinsics.checkNotNullExpressionValue(string, str);
        return mapsAnalyticsEvent.addString(string, str2);
    }

    public static JsonObject m(String str, String str2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(str, str2);
        return jsonObject;
    }

    public static void m(StringBuilder sb, Double d2, String str, Double d3, String str2) {
        sb.append(d2);
        sb.append(str);
        sb.append(d3);
        sb.append(str2);
    }
}
