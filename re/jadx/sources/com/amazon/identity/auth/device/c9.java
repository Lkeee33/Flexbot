package com.amazon.identity.auth.device;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f1395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Exception f1396b;

    public c9(@NonNull JSONObject jSONObject) throws JSONException {
        c(jSONObject);
        if (b(jSONObject)) {
            this.f1396b = a(jSONObject);
            this.f1395a = null;
        } else {
            String strOptString = jSONObject.optString("request_uri");
            this.f1395a = strOptString;
            this.f1396b = TextUtils.isEmpty(strOptString) ? new JSONException("Missing request_uri in JSON response from panda") : null;
        }
    }

    private static Exception a(JSONObject jSONObject) {
        return new Exception(Camera2CameraImpl$$ExternalSyntheticOutline1.m("Error received from panda (", jSONObject.optString("error"), "): ", jSONObject.optString("error_description")));
    }

    private static boolean b(JSONObject jSONObject) {
        return jSONObject.has("error");
    }

    private static void c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            throw new JSONException("PandaPushedAuthorizationResponse JSON is null");
        }
    }

    @Nullable
    public final Exception a() {
        return this.f1396b;
    }

    @Nullable
    public final String b() {
        return this.f1395a;
    }

    public final boolean c() {
        return this.f1396b == null && !TextUtils.isEmpty(this.f1395a);
    }
}
