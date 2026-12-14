package com.amazonaws.services.iot.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class UpdatePackageVersionRequest extends AmazonWebServiceRequest implements Serializable {
    private String action;
    private Map<String, String> attributes;
    private String clientToken;
    private String description;
    private String packageName;
    private String versionName;

    public UpdatePackageVersionRequest addattributesEntry(String str, String str2) {
        if (this.attributes == null) {
            this.attributes = new HashMap();
        }
        if (this.attributes.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.attributes.put(str, str2);
        return this;
    }

    public UpdatePackageVersionRequest clearattributesEntries() {
        this.attributes = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdatePackageVersionRequest)) {
            return false;
        }
        UpdatePackageVersionRequest updatePackageVersionRequest = (UpdatePackageVersionRequest) obj;
        if ((updatePackageVersionRequest.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        if (updatePackageVersionRequest.getPackageName() != null && !updatePackageVersionRequest.getPackageName().equals(getPackageName())) {
            return false;
        }
        if ((updatePackageVersionRequest.getVersionName() == null) ^ (getVersionName() == null)) {
            return false;
        }
        if (updatePackageVersionRequest.getVersionName() != null && !updatePackageVersionRequest.getVersionName().equals(getVersionName())) {
            return false;
        }
        if ((updatePackageVersionRequest.getDescription() == null) ^ (getDescription() == null)) {
            return false;
        }
        if (updatePackageVersionRequest.getDescription() != null && !updatePackageVersionRequest.getDescription().equals(getDescription())) {
            return false;
        }
        if ((updatePackageVersionRequest.getAttributes() == null) ^ (getAttributes() == null)) {
            return false;
        }
        if (updatePackageVersionRequest.getAttributes() != null && !updatePackageVersionRequest.getAttributes().equals(getAttributes())) {
            return false;
        }
        if ((updatePackageVersionRequest.getAction() == null) ^ (getAction() == null)) {
            return false;
        }
        if (updatePackageVersionRequest.getAction() != null && !updatePackageVersionRequest.getAction().equals(getAction())) {
            return false;
        }
        if ((updatePackageVersionRequest.getClientToken() == null) ^ (getClientToken() == null)) {
            return false;
        }
        return updatePackageVersionRequest.getClientToken() == null || updatePackageVersionRequest.getClientToken().equals(getClientToken());
    }

    public String getAction() {
        return this.action;
    }

    public Map<String, String> getAttributes() {
        return this.attributes;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public String getDescription() {
        return this.description;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public int hashCode() {
        return (((((((((((getPackageName() == null ? 0 : getPackageName().hashCode()) + 31) * 31) + (getVersionName() == null ? 0 : getVersionName().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getAttributes() == null ? 0 : getAttributes().hashCode())) * 31) + (getAction() == null ? 0 : getAction().hashCode())) * 31) + (getClientToken() != null ? getClientToken().hashCode() : 0);
    }

    public void setAction(PackageVersionAction packageVersionAction) {
        this.action = packageVersionAction.toString();
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAttributes(Map<String, String> map) {
        this.attributes = map;
    }

    public void setClientToken(String str) {
        this.clientToken = str;
    }

    public void setDescription(String str) {
        this.description = str;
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
            sb.append("versionName: " + getVersionName() + ",");
        }
        if (getDescription() != null) {
            sb.append("description: " + getDescription() + ",");
        }
        if (getAttributes() != null) {
            sb.append("attributes: " + getAttributes() + ",");
        }
        if (getAction() != null) {
            sb.append("action: " + getAction() + ",");
        }
        if (getClientToken() != null) {
            sb.append("clientToken: " + getClientToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public UpdatePackageVersionRequest withAction(PackageVersionAction packageVersionAction) {
        this.action = packageVersionAction.toString();
        return this;
    }

    public UpdatePackageVersionRequest withAction(String str) {
        this.action = str;
        return this;
    }

    public UpdatePackageVersionRequest withAttributes(Map<String, String> map) {
        this.attributes = map;
        return this;
    }

    public UpdatePackageVersionRequest withClientToken(String str) {
        this.clientToken = str;
        return this;
    }

    public UpdatePackageVersionRequest withDescription(String str) {
        this.description = str;
        return this;
    }

    public UpdatePackageVersionRequest withPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public UpdatePackageVersionRequest withVersionName(String str) {
        this.versionName = str;
        return this;
    }
}
