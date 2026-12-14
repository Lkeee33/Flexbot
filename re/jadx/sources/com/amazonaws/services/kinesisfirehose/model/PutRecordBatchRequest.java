package com.amazonaws.services.kinesisfirehose.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PutRecordBatchRequest extends AmazonWebServiceRequest implements Serializable {
    private String deliveryStreamName;
    private List<Record> records;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PutRecordBatchRequest)) {
            return false;
        }
        PutRecordBatchRequest putRecordBatchRequest = (PutRecordBatchRequest) obj;
        if ((putRecordBatchRequest.getDeliveryStreamName() == null) ^ (getDeliveryStreamName() == null)) {
            return false;
        }
        if (putRecordBatchRequest.getDeliveryStreamName() != null && !putRecordBatchRequest.getDeliveryStreamName().equals(getDeliveryStreamName())) {
            return false;
        }
        if ((putRecordBatchRequest.getRecords() == null) ^ (getRecords() == null)) {
            return false;
        }
        return putRecordBatchRequest.getRecords() == null || putRecordBatchRequest.getRecords().equals(getRecords());
    }

    public String getDeliveryStreamName() {
        return this.deliveryStreamName;
    }

    public List<Record> getRecords() {
        return this.records;
    }

    public int hashCode() {
        return (((getDeliveryStreamName() == null ? 0 : getDeliveryStreamName().hashCode()) + 31) * 31) + (getRecords() != null ? getRecords().hashCode() : 0);
    }

    public void setDeliveryStreamName(String str) {
        this.deliveryStreamName = str;
    }

    public void setRecords(Collection<Record> collection) {
        if (collection == null) {
            this.records = null;
        } else {
            this.records = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDeliveryStreamName() != null) {
            sb.append("DeliveryStreamName: " + getDeliveryStreamName() + ",");
        }
        if (getRecords() != null) {
            sb.append("Records: " + getRecords());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PutRecordBatchRequest withDeliveryStreamName(String str) {
        this.deliveryStreamName = str;
        return this;
    }

    public PutRecordBatchRequest withRecords(Collection<Record> collection) {
        setRecords(collection);
        return this;
    }

    public PutRecordBatchRequest withRecords(Record... recordArr) {
        if (getRecords() == null) {
            this.records = new ArrayList(recordArr.length);
        }
        for (Record record : recordArr) {
            this.records.add(record);
        }
        return this;
    }
}
