package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageRequest extends AmazonWebServiceRequest implements Serializable {
    private String packageName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetPackageRequest)) {
            return false;
        }
        GetPackageRequest getPackageRequest = (GetPackageRequest) obj;
        if ((getPackageRequest.getPackageName() == null) ^ (getPackageName() == null)) {
            return false;
        }
        return getPackageRequest.getPackageName() == null || getPackageRequest.getPackageName().equals(getPackageName());
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return 31 + (getPackageName() == null ? 0 : getPackageName().hashCode());
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getPackageName() != null) {
            sb.append("packageName: " + getPackageName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetPackageRequest withPackageName(String str) {
        this.packageName = str;
        return this;
    }
}
