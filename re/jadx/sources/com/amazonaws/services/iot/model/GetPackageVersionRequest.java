package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageVersionRequest extends AmazonWebServiceRequest implements Serializable {
    private String packageName;
    private String versionName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetPackageVersionRequest)) {
            return false;
        }
        GetPackageVersionRequest getPackageVersionRequest = (GetPackageVersionRequest) obj;
        if ((getPackageVersionRequest.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        if (getPackageVersionRequest.getPackageName() != null && !getPackageVersionRequest.getPackageName().equals(getPackageName())) {
            return false;
        }
        if ((getPackageVersionRequest.getVersionName() == null) ^ (getVersionName() == null)) {
            return false;
        }
        return getPackageVersionRequest.getVersionName() == null || getPackageVersionRequest.getVersionName().equals(getVersionName());
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return (((getPackageName() == null ? 0 : getPackageName().hashCode()) + 31) * 31) + (getVersionName() != null ? getVersionName().hashCode() : 0);
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageName() != null) {
            sb.append("packageName: " + getPackageName() + ",");
        }
        if (getVersionName() != null) {
            sb.append("versionName: " + getVersionName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetPackageVersionRequest withPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public GetPackageVersionRequest withVersionName(String str) {
        this.versionName = str;
        return this;
    }
}
