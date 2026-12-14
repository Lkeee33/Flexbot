package com.amazonaws.services.iot.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageVersionResult implements Serializable {
    private Map<String, String> attributes;
    private Date creationDate;
    private String description;
    private String errorReason;
    private Date lastModifiedDate;
    private String packageName;
    private String packageVersionArn;
    private String status;
    private String versionName;

    public GetPackageVersionResult addattributesEntry(String str, String str2) {
        if (this.attributes == null) {
            this.attributes = new HashMap();
        }
        if (this.attributes.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.attributes.put(str, str2);
        return this;
    }

    public GetPackageVersionResult clearattributesEntries() {
        this.attributes = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetPackageVersionResult)) {
            return false;
        }
        GetPackageVersionResult getPackageVersionResult = (GetPackageVersionResult) obj;
        if ((getPackageVersionResult.getPackageVersionArn() == null) ^ (getPackageVersionArn() == null)) {
            return false;
        }
        if (getPackageVersionResult.getPackageVersionArn() != null && !getPackageVersionResult.getPackageVersionArn().equals(getPackageVersionArn())) {
            return false;
        }
        if ((getPackageVersionResult.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        if (getPackageVersionResult.getPackageName() != null && !getPackageVersionResult.getPackageName().equals(getPackageName())) {
            return false;
        }
        if ((getPackageVersionResult.getVersionName() == null) ^ (getVersionName() == null)) {
            return false;
        }
        if (getPackageVersionResult.getVersionName() != null && !getPackageVersionResult.getVersionName().equals(getVersionName())) {
            return false;
        }
        if ((getPackageVersionResult.getDescription() == null) ^ (getDescription() == null)) {
            return false;
        }
        if (getPackageVersionResult.getDescription() != null && !getPackageVersionResult.getDescription().equals(getDescription())) {
            return false;
        }
        if ((getPackageVersionResult.getAttributes() == null) ^ (getAttributes() == null)) {
            return false;
        }
        if (getPackageVersionResult.getAttributes() != null && !getPackageVersionResult.getAttributes().equals(getAttributes())) {
            return false;
        }
        if ((getPackageVersionResult.getStatus() == null) ^ (getStatus() == null)) {
            return false;
        }
        if (getPackageVersionResult.getStatus() != null && !getPackageVersionResult.getStatus().equals(getStatus())) {
            return false;
        }
        if ((getPackageVersionResult.getErrorReason() == null) ^ (getErrorReason() == null)) {
            return false;
        }
        if (getPackageVersionResult.getErrorReason() != null && !getPackageVersionResult.getErrorReason().equals(getErrorReason())) {
            return false;
        }
        if ((getPackageVersionResult.getCreationDate() == null) ^ (getCreationDate() == null)) {
            return false;
        }
        if (getPackageVersionResult.getCreationDate() != null && !getPackageVersionResult.getCreationDate().equals(getCreationDate())) {
            return false;
        }
        if ((getPackageVersionResult.getLastModifiedDate() == null) ^ (getLastModifiedDate() == null)) {
            return false;
        }
        return getPackageVersionResult.getLastModifiedDate() == null || getPackageVersionResult.getLastModifiedDate().equals(getLastModifiedDate());
    }

    public Map<String, String> getAttributes() {
        return this.attributes;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public String getDescription() {
        return this.description;
    }

    public String getErrorReason() {
        return this.errorReason;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPackageVersionArn() {
        return this.packageVersionArn;
    }

    public String getStatus() {
        return this.status;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return (((((((((((((((((getPackageVersionArn() == null ? 0 : getPackageVersionArn().hashCode()) + 31) * 31) + (getPackageName() == null ? 0 : getPackageName().hashCode())) * 31) + (getVersionName() == null ? 0 : getVersionName().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getAttributes() == null ? 0 : getAttributes().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getErrorReason() == null ? 0 : getErrorReason().hashCode())) * 31) + (getCreationDate() == null ? 0 : getCreationDate().hashCode())) * 31) + (getLastModifiedDate() != null ? getLastModifiedDate().hashCode() : 0);
    }

    public void setAttributes(Map<String, String> map) {
        this.attributes = map;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setErrorReason(String str) {
        this.errorReason = str;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPackageVersionArn(String str) {
        this.packageVersionArn = str;
    }

    public void setStatus(PackageVersionStatus packageVersionStatus) {
        this.status = packageVersionStatus.toString();
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageVersionArn() != null) {
            sb.append("packageVersionArn: " + getPackageVersionArn() + ",");
        }
        if (getPackageName() != null) {
            sb.append("packageName: " + getPackageName() + ",");
        }
        if (getVersionName() != null) {
            sb.append("versionName: " + getVersionName() + ",");
        }
        if (getDescription() != null) {
            sb.append("description: " + getDescription() + ",");
        }
        if (getAttributes() != null) {
            sb.append("attributes: " + getAttributes() + ",");
        }
        if (getStatus() != null) {
            sb.append("status: " + getStatus() + ",");
        }
        if (getErrorReason() != null) {
            sb.append("errorReason: " + getErrorReason() + ",");
        }
        if (getCreationDate() != null) {
            sb.append("creationDate: " + getCreationDate() + ",");
        }
        if (getLastModifiedDate() != null) {
            sb.append("lastModifiedDate: " + getLastModifiedDate());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetPackageVersionResult withAttributes(Map<String, String> map) {
        this.attributes = map;
        return this;
    }

    public GetPackageVersionResult withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public GetPackageVersionResult withDescription(String str) {
        this.description = str;
        return this;
    }

    public GetPackageVersionResult withErrorReason(String str) {
        this.errorReason = str;
        return this;
    }

    public GetPackageVersionResult withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
        return this;
    }

    public GetPackageVersionResult withPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public GetPackageVersionResult withPackageVersionArn(String str) {
        this.packageVersionArn = str;
        return this;
    }

    public GetPackageVersionResult withStatus(PackageVersionStatus packageVersionStatus) {
        this.status = packageVersionStatus.toString();
        return this;
    }

    public GetPackageVersionResult withStatus(String str) {
        this.status = str;
        return this;
    }

    public GetPackageVersionResult withVersionName(String str) {
        this.versionName = str;
        return this;
    }
}
