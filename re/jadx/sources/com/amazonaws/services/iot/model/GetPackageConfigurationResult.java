package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageConfigurationResult implements Serializable {
    private VersionUpdateByJobsConfig versionUpdateByJobsConfig;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetPackageConfigurationResult)) {
            return false;
        }
        GetPackageConfigurationResult getPackageConfigurationResult = (GetPackageConfigurationResult) obj;
        if ((getPackageConfigurationResult.getVersionUpdateByJobsConfig() == null) ^ (getVersionUpdateByJobsConfig() == null)) {
            return false;
        }
        return getPackageConfigurationResult.getVersionUpdateByJobsConfig() == null || getPackageConfigurationResult.getVersionUpdateByJobsConfig().equals(getVersionUpdateByJobsConfig());
    }

    public VersionUpdateByJobsConfig getVersionUpdateByJobsConfig() {
        return this.versionUpdateByJobsConfig;
    }

    public int hashCode() {
        return 31 + (getVersionUpdateByJobsConfig() == null ? 0 : getVersionUpdateByJobsConfig().hashCode());
    }

    public void setVersionUpdateByJobsConfig(VersionUpdateByJobsConfig versionUpdateByJobsConfig) {
        this.versionUpdateByJobsConfig = versionUpdateByJobsConfig;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getVersionUpdateByJobsConfig() != null) {
            sb.append("versionUpdateByJobsConfig: " + getVersionUpdateByJobsConfig());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetPackageConfigurationResult withVersionUpdateByJobsConfig(VersionUpdateByJobsConfig versionUpdateByJobsConfig) {
        this.versionUpdateByJobsConfig = versionUpdateByJobsConfig;
        return this;
    }
}
