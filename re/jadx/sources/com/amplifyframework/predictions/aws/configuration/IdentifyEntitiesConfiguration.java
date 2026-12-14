package com.amplifyframework.predictions.aws.configuration;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.predictions.aws.NetworkPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
public final class IdentifyEntitiesConfiguration {
    private static final String CONFIG_NAME = "identifyEntities";
    private static final int MAX_VALID_ENTITIES = 50;
    private final boolean celebrityDetectionEnabled;
    private final String collectionId;
    private final boolean generalEntityDetection;
    private final int maxEntities;
    private final NetworkPolicy networkPolicy;

    private IdentifyEntitiesConfiguration(int i2, String str, boolean z2, boolean z3, NetworkPolicy networkPolicy) {
        this.maxEntities = i2;
        this.collectionId = str;
        this.generalEntityDetection = z2;
        this.celebrityDetectionEnabled = z3;
        this.networkPolicy = networkPolicy;
    }

    @Nullable
    public static IdentifyEntitiesConfiguration fromJson(@NonNull JSONObject jSONObject) throws JSONException {
        String string;
        int i2;
        boolean z2;
        if (!jSONObject.has(CONFIG_NAME)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(CONFIG_NAME);
        String string2 = jSONObject2.getString("celebrityDetectionEnabled");
        String string3 = jSONObject2.getString("defaultNetworkPolicy");
        boolean z3 = Boolean.parseBoolean(string2);
        NetworkPolicy networkPolicyFromKey = NetworkPolicy.fromKey(string3);
        try {
            String string4 = jSONObject2.getString("maxEntities");
            string = jSONObject2.getString("collectionId");
            int i3 = Integer.parseInt(string4);
            z2 = i3 < 1 || i3 > 50;
            i2 = i3;
        } catch (IllegalArgumentException | JSONException unused) {
            string = "";
            i2 = 0;
            z2 = true;
        }
        return new IdentifyEntitiesConfiguration(i2, string, z2, z3, networkPolicyFromKey);
    }

    @NonNull
    public String getCollectionId() {
        return this.collectionId;
    }

    public int getMaxEntities() {
        return this.maxEntities;
    }

    @NonNull
    public NetworkPolicy getNetworkPolicy() {
        return this.networkPolicy;
    }

    public boolean isCelebrityDetectionEnabled() {
        return this.celebrityDetectionEnabled;
    }

    public boolean isGeneralEntityDetection() {
        return this.generalEntityDetection;
    }
}
