package com.amazon.identity.frc.FrcCookiesManager;

import android.text.TextUtils;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.identity.frc.FrcCookiesManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FrcCookiesManager.java */
/* JADX INFO: loaded from: classes24.dex */
public final class b extends JSONObject {
    @Override // org.json.JSONObject
    public final JSONObject put(String str, Object obj) throws JSONException {
        if ((obj == null || TextUtils.isEmpty(obj.toString().trim())) && FrcCookiesManager.f3065b.contains(str)) {
            ArraySet$$ExternalSyntheticOutline0.m("MissingMandatoryFrcCookie:", str, FrcCookiesManager.f3066c);
        }
        return ((obj instanceof String) && TextUtils.isEmpty((String) obj)) ? this : super.put(str, obj);
    }
}
