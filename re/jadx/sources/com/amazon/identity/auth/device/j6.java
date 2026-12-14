package com.amazon.identity.auth.device;

import android.text.TextUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class j6 {
    public static String a(String str, String str2, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                    return jSONObject.getString(str);
                }
            } catch (JSONException e2) {
                o7.b("JSONHelpers", "Problem parsing JSON for key " + str + ". Error: " + e2.getMessage());
            }
        }
        return str2;
    }

    public static String a(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(String.format("\"%s\":\"%s\"", entry.getKey(), entry.getValue()));
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_PREFIX, TextUtils.join(", ", arrayList), VectorFormat.DEFAULT_SUFFIX);
    }

    public static JSONObject a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has(str) || jSONObject.isNull(str)) {
                return null;
            }
            return jSONObject.getJSONObject(str);
        } catch (JSONException e2) {
            o7.b("JSONHelpers", "Problem parsing JSON for key " + str + ". Error: " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static JSONObject a(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream errorStream;
        boolean z2;
        InputStream inputStream = null;
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
                z2 = false;
            } catch (IOException unused) {
                errorStream = httpURLConnection.getErrorStream();
                z2 = true;
            }
            if (errorStream == null) {
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException unused2) {
                        o7.a("JSONHelpers", "IOException thrown closing input stream");
                    }
                }
                return null;
            }
            try {
                try {
                    String str = new String(fc.a(errorStream));
                    o7.a("Request to %s received response %s", httpURLConnection.getURL().toString(), str);
                    if (z2) {
                        o7.a("Request to %s received error code %s and response %s", httpURLConnection.getURL().toString(), Integer.toString(httpURLConnection.getResponseCode()), str);
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    try {
                        errorStream.close();
                    } catch (IOException unused3) {
                        o7.a("JSONHelpers", "IOException thrown closing input stream");
                    }
                    return jSONObject;
                } catch (IOException e2) {
                    o7.a("JSONHelpers", "Could not parse response because of network issue", e2);
                    try {
                        errorStream.close();
                    } catch (IOException unused4) {
                        o7.a("JSONHelpers", "IOException thrown closing input stream");
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = errorStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused5) {
                        o7.a("JSONHelpers", "IOException thrown closing input stream");
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static boolean a(JSONObject jSONObject, String str) {
        try {
            if (!jSONObject.has(str) || jSONObject.isNull(str)) {
                return false;
            }
            return jSONObject.getBoolean(str);
        } catch (JSONException e2) {
            o7.b("JSONHelpers", "Problem parsing JSON for key " + str + ". Error: " + e2.getMessage());
            return false;
        }
    }
}
