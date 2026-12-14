package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class CreateProvisioningClaimRequest extends AmazonWebServiceRequest implements Serializable {
    private String templateName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateProvisioningClaimRequest)) {
            return false;
        }
        CreateProvisioningClaimRequest createProvisioningClaimRequest = (CreateProvisioningClaimRequest) obj;
        if ((createProvisioningClaimRequest.getTemplateName() == null) ^ (getTemplateName() == null)) {
            return false;
        }
        return createProvisioningClaimRequest.getTemplateName() == null || createProvisioningClaimRequest.getTemplateName().equals(getTemplateName());
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public int hashCode() {
        return 31 + (getTemplateName() == null ? 0 : getTemplateName().hashCode());
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTemplateName() != null) {
            sb.append("templateName: " + getTemplateName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public CreateProvisioningClaimRequest withTemplateName(String str) {
        this.templateName = str;
        return this;
    }
}
