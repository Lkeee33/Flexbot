package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class GetRegistrationCodeResult implements Serializable {
    private String registrationCode;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetRegistrationCodeResult)) {
            return false;
        }
        GetRegistrationCodeResult getRegistrationCodeResult = (GetRegistrationCodeResult) obj;
        if ((getRegistrationCodeResult.getRegistrationCode() == null) ^ (getRegistrationCode() == null)) {
            return false;
        }
        return getRegistrationCodeResult.getRegistrationCode() == null || getRegistrationCodeResult.getRegistrationCode().equals(getRegistrationCode());
    }

    public String getRegistrationCode() {
        return this.registrationCode;
    }

    public int hashCode() {
        return 31 + (getRegistrationCode() == null ? 0 : getRegistrationCode().hashCode());
    }

    public void setRegistrationCode(String str) {
        this.registrationCode = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getRegistrationCode() != null) {
            sb.append("registrationCode: " + getRegistrationCode());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public GetRegistrationCodeResult withRegistrationCode(String str) {
        this.registrationCode = str;
        return this;
    }
}
