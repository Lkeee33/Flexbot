package com.amazonaws.services.logs.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PutDestinationResult implements Serializable {
    private Destination destination;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PutDestinationResult)) {
            return false;
        }
        PutDestinationResult putDestinationResult = (PutDestinationResult) obj;
        if ((putDestinationResult.getDestination() == null) ^ (getDestination() == null)) {
            return false;
        }
        return putDestinationResult.getDestination() == null || putDestinationResult.getDestination().equals(getDestination());
    }

    public Destination getDestination() {
        return this.destination;
    }

    public int hashCode() {
        return 31 + (getDestination() == null ? 0 : getDestination().hashCode());
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDestination() != null) {
            sb.append("destination: " + getDestination());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PutDestinationResult withDestination(Destination destination) {
        this.destination = destination;
        return this;
    }
}
