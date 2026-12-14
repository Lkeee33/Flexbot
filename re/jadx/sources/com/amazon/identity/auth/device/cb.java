package com.amazon.identity.auth.device;

import android.content.Context;
import com.amazon.texmexconfig.models.Constants;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class cb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static cb f1419c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f1420a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y6 f1421b;

    private cb(Context context) {
        this.f1421b = y6.b(context, "regulation_logic_storage");
    }

    public static synchronized cb a(Context context) {
        try {
            if (f1419c == null) {
                f1419c = new cb(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1419c;
    }

    public final synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = null;
        try {
            try {
                String strD = (String) this.f1420a.get("privacy_regulations_json");
                if (strD == null) {
                    strD = this.f1421b.d("privacy_regulations_json");
                    if (strD != null) {
                        this.f1420a.put("privacy_regulations_json", strD);
                    } else {
                        strD = null;
                    }
                }
                if (strD != null) {
                    jSONObject = new JSONObject(strD);
                }
            } catch (JSONException e2) {
                o7.a("RegulationLogicStorage", "JSON parsing error while getting JSON from storage", e2);
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final synchronized void a(String str) {
        this.f1421b.a("last_app_version", str);
    }

    public final synchronized void a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.toString();
        this.f1420a.put("privacy_regulations_json", string);
        this.f1421b.a("privacy_regulations_json", string);
        String string2 = Long.toString(jSONObject.getLong(Constants.TEXMEX_TTL));
        this.f1420a.put("ttl_in_millisec", string2);
        this.f1421b.a("ttl_in_millisec", string2);
        String string3 = Long.toString(System.currentTimeMillis());
        this.f1420a.put("last_updated_timestamp", string3);
        this.f1421b.a("last_updated_timestamp", string3);
    }

    public final synchronized String b() {
        return this.f1421b.d("last_app_version");
    }

    public final synchronized Long c() {
        Long lValueOf;
        String strD = (String) this.f1420a.get("last_updated_timestamp");
        lValueOf = null;
        if (strD == null) {
            strD = this.f1421b.d("last_updated_timestamp");
            if (strD != null) {
                this.f1420a.put("last_updated_timestamp", strD);
            } else {
                strD = null;
            }
        }
        if (strD != null) {
            try {
                lValueOf = Long.valueOf(strD);
            } catch (Exception unused) {
            }
        }
        return lValueOf;
    }

    public final synchronized Long d() {
        Long lValueOf;
        String strD = (String) this.f1420a.get("ttl_in_millisec");
        if (strD == null) {
            strD = this.f1421b.d("ttl_in_millisec");
            if (strD != null) {
                this.f1420a.put("ttl_in_millisec", strD);
            } else {
                strD = null;
            }
        }
        if (strD == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(strD);
            } catch (Exception unused) {
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            return lValueOf;
        }
        JSONObject jSONObjectA = a();
        if (jSONObjectA != null) {
            try {
                return Long.valueOf(jSONObjectA.getLong(Constants.TEXMEX_TTL));
            } catch (JSONException unused2) {
                o7.d("RegulationLogicStorage", "Couldn't get TTL from JSON");
                return null;
            }
        }
        return null;
    }

    public final synchronized Boolean e() {
        try {
            Long lD = d();
            Long lC = c();
            if (lD != null && lC != null && !lD.equals(0L) && !lC.equals(0L)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                return Boolean.valueOf(jCurrentTimeMillis < lD.longValue() + lC.longValue() && jCurrentTimeMillis >= lC.longValue());
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            throw th;
        }
    }
}
