package com.amazonaws.services.logs.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DeleteDestinationRequest extends AmazonWebServiceRequest implements Serializable {
    private String destinationName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeleteDestinationRequest)) {
            return false;
        }
        DeleteDestinationRequest deleteDestinationRequest = (DeleteDestinationRequest) obj;
        if ((deleteDestinationRequest.getDestinationName() == null) ^ (getDestinationName() == null)) {
            return false;
        }
        return deleteDestinationRequest.getDestinationName() == null || deleteDestinationRequest.getDestinationName().equals(getDestinationName());
    }

    public String getDestinationName() {
        return this.destinationName;
    }

    public int hashCode() {
        return 31 + (getDestinationName() == null ? 0 : getDestinationName().hashCode());
    }

    public void setDestinationName(String str) {
        this.destinationName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDestinationName() != null) {
            sb.append("destinationName: " + getDestinationName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DeleteDestinationRequest withDestinationName(String str) {
        this.destinationName = str;
        return this;
    }
}
