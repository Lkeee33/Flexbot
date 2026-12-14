package com.amplifyframework.predictions.aws.configuration;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.amplifyframework.predictions.aws.NetworkPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
public final class SpeechGeneratorConfiguration {
    private static final String CONFIG_NAME = "speechGenerator";
    private final String language;
    private final NetworkPolicy networkPolicy;
    private final String voice;

    private SpeechGeneratorConfiguration(String str, String str2, NetworkPolicy networkPolicy) {
        this.voice = str;
        this.language = str2;
        this.networkPolicy = networkPolicy;
    }

    @Nullable
    public static SpeechGeneratorConfiguration fromJson(@NonNull JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(CONFIG_NAME)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(CONFIG_NAME);
        return new SpeechGeneratorConfiguration(jSONObject2.getString("voice"), jSONObject2.getString(DeviceInformationInspector.LANGUAGE), NetworkPolicy.fromKey(jSONObject2.getString("defaultNetworkPolicy")));
    }

    @NonNull
    public String getLanguage() {
        return this.language;
    }

    @NonNull
    public NetworkPolicy getNetworkPolicy() {
        return this.networkPolicy;
    }

    @NonNull
    public String getVoice() {
        return this.voice;
    }
}
