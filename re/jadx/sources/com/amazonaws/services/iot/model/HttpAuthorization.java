package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class HttpAuthorization implements Serializable {
    private SigV4Authorization sigv4;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HttpAuthorization)) {
            return false;
        }
        HttpAuthorization httpAuthorization = (HttpAuthorization) obj;
        if ((httpAuthorization.getSigv4() == null) ^ (getSigv4() == null)) {
            return false;
        }
        return httpAuthorization.getSigv4() == null || httpAuthorization.getSigv4().equals(getSigv4());
    }

    public SigV4Authorization getSigv4() {
        return this.sigv4;
    }

    public int hashCode() {
        return 31 + (getSigv4() == null ? 0 : getSigv4().hashCode());
    }

    public void setSigv4(SigV4Authorization sigV4Authorization) {
        this.sigv4 = sigV4Authorization;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getSigv4() != null) {
            sb.append("sigv4: " + getSigv4());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public HttpAuthorization withSigv4(SigV4Authorization sigV4Authorization) {
        this.sigv4 = sigV4Authorization;
        return this;
    }
}
