package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class HttpUrlDestinationSummary implements Serializable {
    private String confirmationUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof HttpUrlDestinationSummary)) {
            return false;
        }
        HttpUrlDestinationSummary httpUrlDestinationSummary = (HttpUrlDestinationSummary) obj;
        if ((httpUrlDestinationSummary.getConfirmationUrl() == null) ^ (getConfirmationUrl() == null)) {
            return false;
        }
        return httpUrlDestinationSummary.getConfirmationUrl() == null || httpUrlDestinationSummary.getConfirmationUrl().equals(getConfirmationUrl());
    }

    public String getConfirmationUrl() {
        return this.confirmationUrl;
    }

    public int hashCode() {
        return 31 + (getConfirmationUrl() == null ? 0 : getConfirmationUrl().hashCode());
    }

    public void setConfirmationUrl(String str) {
        this.confirmationUrl = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getConfirmationUrl() != null) {
            sb.append("confirmationUrl: " + getConfirmationUrl());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public HttpUrlDestinationSummary withConfirmationUrl(String str) {
        this.confirmationUrl = str;
        return this;
    }
}
