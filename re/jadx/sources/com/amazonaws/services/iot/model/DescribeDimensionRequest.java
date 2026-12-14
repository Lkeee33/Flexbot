package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeDimensionRequest extends AmazonWebServiceRequest implements Serializable {
    private String name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeDimensionRequest)) {
            return false;
        }
        DescribeDimensionRequest describeDimensionRequest = (DescribeDimensionRequest) obj;
        if ((describeDimensionRequest.getName() == null) ^ (getName() == null)) {
            return false;
        }
        return describeDimensionRequest.getName() == null || describeDimensionRequest.getName().equals(getName());
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return 31 + (getName() == null ? 0 : getName().hashCode());
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getName() != null) {
            sb.append("name: " + getName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeDimensionRequest withName(String str) {
        this.name = str;
        return this;
    }
}
