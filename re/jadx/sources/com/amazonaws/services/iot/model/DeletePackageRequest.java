package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DeletePackageRequest extends AmazonWebServiceRequest implements Serializable {
    private String clientToken;
    private String packageName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeletePackageRequest)) {
            return false;
        }
        DeletePackageRequest deletePackageRequest = (DeletePackageRequest) obj;
        if ((deletePackageRequest.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        if (deletePackageRequest.getPackageName() != null && !deletePackageRequest.getPackageName().equals(getPackageName())) {
            return false;
        }
        if ((deletePackageRequest.getClientToken() == null) ^ (getClientToken() == null)) {
            return false;
        }
        return deletePackageRequest.getClientToken() == null || deletePackageRequest.getClientToken().equals(getClientToken());
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return (((getPackageName() == null ? 0 : getPackageName().hashCode()) + 31) * 31) + (getClientToken() != null ? getClientToken().hashCode() : 0);
    }

    public void setClientToken(String str) {
        this.clientToken = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageName() != null) {
            sb.append("packageName: " + getPackageName() + ",");
        }
        if (getClientToken() != null) {
            sb.append("clientToken: " + getClientToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DeletePackageRequest withClientToken(String str) {
        this.clientToken = str;
        return this;
    }

    public DeletePackageRequest withPackageName(String str) {
        this.packageName = str;
        return this;
    }
}
