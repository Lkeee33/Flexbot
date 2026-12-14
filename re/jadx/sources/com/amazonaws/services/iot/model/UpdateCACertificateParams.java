package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class UpdateCACertificateParams implements Serializable {
    private String action;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateCACertificateParams)) {
            return false;
        }
        UpdateCACertificateParams updateCACertificateParams = (UpdateCACertificateParams) obj;
        if ((updateCACertificateParams.getAction() == null) ^ (getAction() == null)) {
            return false;
        }
        return updateCACertificateParams.getAction() == null || updateCACertificateParams.getAction().equals(getAction());
    }

    public String getAction() {
        return this.action;
    }

    public int hashCode() {
        return 31 + (getAction() == null ? 0 : getAction().hashCode());
    }

    public void setAction(CACertificateUpdateAction cACertificateUpdateAction) {
        this.action = cACertificateUpdateAction.toString();
    }

    public void setAction(String str) {
        this.action = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAction() != null) {
            sb.append("action: " + getAction());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public UpdateCACertificateParams withAction(CACertificateUpdateAction cACertificateUpdateAction) {
        this.action = cACertificateUpdateAction.toString();
        return this;
    }

    public UpdateCACertificateParams withAction(String str) {
        this.action = str;
        return this;
    }
}
