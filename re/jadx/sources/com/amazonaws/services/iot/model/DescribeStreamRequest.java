package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeStreamRequest extends AmazonWebServiceRequest implements Serializable {
    private String streamId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeStreamRequest)) {
            return false;
        }
        DescribeStreamRequest describeStreamRequest = (DescribeStreamRequest) obj;
        if ((describeStreamRequest.getStreamId() == null) ^ (getStreamId() == null)) {
            return false;
        }
        return describeStreamRequest.getStreamId() == null || describeStreamRequest.getStreamId().equals(getStreamId());
    }

    public String getStreamId() {
        return this.streamId;
    }

    public int hashCode() {
        return 31 + (getStreamId() == null ? 0 : getStreamId().hashCode());
    }

    public void setStreamId(String str) {
        this.streamId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getStreamId() != null) {
            sb.append("streamId: " + getStreamId());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeStreamRequest withStreamId(String str) {
        this.streamId = str;
        return this;
    }
}
