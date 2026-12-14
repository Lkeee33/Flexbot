package com.amazon.rabbit.android.data.remoteconfig.model;

/* JADX INFO: loaded from: classes3.dex */
public class ConfigSpecifications {
    private AppVersions appVersions;
    private Features features;

    public ConfigSpecifications() {
        this(null, null);
    }

    private ConfigSpecifications(AppVersions appVersions, Features features) {
        this.appVersions = appVersions;
        this.features = features;
    }

    public AppVersions getAppVersions() {
        return this.appVersions;
    }

    public Features getFeatures() {
        return this.features;
    }
}
