package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetOTAUpdateRequest extends AmazonWebServiceRequest implements Serializable {
    private String otaUpdateId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetOTAUpdateRequest)) {
            return false;
        }
        GetOTAUpdateRequest getOTAUpdateRequest = (GetOTAUpdateRequest) obj;
        if ((getOTAUpdateRequest.getOtaUpdateId() == null) ^ (getOtaUpdateId() == null)) {
            return false;
        }
        return getOTAUpdateRequest.getOtaUpdateId() == null || getOTAUpdateRequest.getOtaUpdateId().equals(getOtaUpdateId());
    }

    public String getOtaUpdateId() {
        return this.otaUpdateId;
    }

    public int hashCode() {
        return 31 + (getOtaUpdateId() == null ? 0 : getOtaUpdateId().hashCode());
    }

    public void setOtaUpdateId(String str) {
        this.otaUpdateId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getOtaUpdateId() != null) {
            sb.append("otaUpdateId: " + getOtaUpdateId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetOTAUpdateRequest withOtaUpdateId(String str) {
        this.otaUpdateId = str;
        return this;
    }
}
