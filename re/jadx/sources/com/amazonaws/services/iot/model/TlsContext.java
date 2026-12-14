package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TlsContext implements Serializable {
    private String serverName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TlsContext)) {
            return false;
        }
        TlsContext tlsContext = (TlsContext) obj;
        if ((tlsContext.getServerName() == null) ^ (getServerName() == null)) {
            return false;
        }
        return tlsContext.getServerName() == null || tlsContext.getServerName().equals(getServerName());
    }

    public String getServerName() {
        return this.serverName;
    }

    public int hashCode() {
        return 31 + (getServerName() == null ? 0 : getServerName().hashCode());
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getServerName() != null) {
            sb.append("serverName: " + getServerName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TlsContext withServerName(String str) {
        this.serverName = str;
        return this;
    }
}
