package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TlsConfig implements Serializable {
    private String securityPolicy;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TlsConfig)) {
            return false;
        }
        TlsConfig tlsConfig = (TlsConfig) obj;
        if ((tlsConfig.getSecurityPolicy() == null) ^ (getSecurityPolicy() == null)) {
            return false;
        }
        return tlsConfig.getSecurityPolicy() == null || tlsConfig.getSecurityPolicy().equals(getSecurityPolicy());
    }

    public String getSecurityPolicy() {
        return this.securityPolicy;
    }

    public int hashCode() {
        return 31 + (getSecurityPolicy() == null ? 0 : getSecurityPolicy().hashCode());
    }

    public void setSecurityPolicy(String str) {
        this.securityPolicy = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getSecurityPolicy() != null) {
            sb.append("securityPolicy: " + getSecurityPolicy());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TlsConfig withSecurityPolicy(String str) {
        this.securityPolicy = str;
        return this;
    }
}
