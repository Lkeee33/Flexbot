package com.amazonaws.mobileconnectors.remoteconfiguration.internal.model;

import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;

/* JADX INFO: loaded from: classes18.dex */
public class RemoteConfigurationImpl implements RemoteConfiguration {
    private final String mAppConfigurationId;
    private final Configuration mConfiguration;
    private final String mEntityTag;
    private final int mOrigin;
    private final boolean mUpdate;

    public RemoteConfigurationImpl(Configuration configuration, String str, int i2, String str2, boolean z2) {
        if (str == null) {
            throw new NullPointerException("The Application Configuration ID may not be null");
        }
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new IllegalArgumentException("Invalid configuration origin.");
        }
        this.mConfiguration = configuration;
        this.mAppConfigurationId = str;
        this.mOrigin = i2;
        this.mEntityTag = str2;
        this.mUpdate = z2;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public String getAppConfigurationId() {
        return this.mAppConfigurationId;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public Configuration getConfiguration() {
        return this.mConfiguration;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public String getEntityTag() {
        return this.mEntityTag;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public int getOrigin() {
        return this.mOrigin;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public boolean isUpdate() {
        return this.mUpdate;
    }
}
