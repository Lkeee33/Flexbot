package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class c6 {

    /* JADX INFO: compiled from: DCP */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f1390b;

        public a(String str, Bundle bundle) {
            this.f1389a = str;
            this.f1390b = bundle;
        }
    }

    public static String a(a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(LocationCadenceMessageParser.KEY_COMMAND, aVar.f1389a);
            jSONObject.put("parameters", l9.a(aVar.f1390b));
            return jSONObject.toString();
        } catch (JSONException e2) {
            o7.a("IMPDataProviderHelper", "Something went wrong converting command to jsonString", e2);
            return null;
        }
    }
}
