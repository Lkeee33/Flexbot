package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class SecurityProfileTarget implements Serializable {
    private String arn;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SecurityProfileTarget)) {
            return false;
        }
        SecurityProfileTarget securityProfileTarget = (SecurityProfileTarget) obj;
        if ((securityProfileTarget.getArn() == null) ^ (getArn() == null)) {
            return false;
        }
        return securityProfileTarget.getArn() == null || securityProfileTarget.getArn().equals(getArn());
    }

    public String getArn() {
        return this.arn;
    }

    public int hashCode() {
        return 31 + (getArn() == null ? 0 : getArn().hashCode());
    }

    public void setArn(String str) {
        this.arn = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getArn() != null) {
            sb.append("arn: " + getArn());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public SecurityProfileTarget withArn(String str) {
        this.arn = str;
        return this;
    }
}
