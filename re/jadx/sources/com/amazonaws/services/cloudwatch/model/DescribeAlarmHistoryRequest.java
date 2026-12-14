package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAlarmHistoryRequest extends AmazonWebServiceRequest implements Serializable {
    private String alarmName;
    private Date endDate;
    private String historyItemType;
    private Integer maxRecords;
    private String nextToken;
    private Date startDate;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeAlarmHistoryRequest)) {
            return false;
        }
        DescribeAlarmHistoryRequest describeAlarmHistoryRequest = (DescribeAlarmHistoryRequest) obj;
        if ((describeAlarmHistoryRequest.getAlarmName() == null) ^ (getAlarmName() == null)) {
            return false;
        }
        if (describeAlarmHistoryRequest.getAlarmName() != null && !describeAlarmHistoryRequest.getAlarmName().equals(getAlarmName())) {
            return false;
        }
        if ((describeAlarmHistoryRequest.getHistoryItemType() == null) ^ (getHistoryItemType() == null)) {
            return false;
        }
        if (describeAlarmHistoryRequest.getHistoryItemType() != null && !describeAlarmHistoryRequest.getHistoryItemType().equals(getHistoryItemType())) {
            return false;
        }
        if ((describeAlarmHistoryRequest.getStartDate() == null) ^ (getStartDate() == null)) {
            return false;
        }
        if (describeAlarmHistoryRequest.getStartDate() != null && !describeAlarmHistoryRequest.getStartDate().equals(getStartDate())) {
            return false;
        }
        if ((describeAlarmHistoryRequest.getEndDate() == null) ^ (getEndDate() == null)) {
            return false;
        }
        if (describeAlarmHistoryRequest.getEndDate() != null && !describeAlarmHistoryRequest.getEndDate().equals(getEndDate())) {
            return false;
        }
        if ((describeAlarmHistoryRequest.getMaxRecords() == null) ^ (getMaxRecords() == null)) {
            return false;
        }
        if (describeAlarmHistoryRequest.getMaxRecords() != null && !describeAlarmHistoryRequest.getMaxRecords().equals(getMaxRecords())) {
            return false;
        }
        if ((describeAlarmHistoryRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return describeAlarmHistoryRequest.getNextToken() == null || describeAlarmHistoryRequest.getNextToken().equals(getNextToken());
    }

    public String getAlarmName() {
        return this.alarmName;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public String getHistoryItemType() {
        return this.historyItemType;
    }

    public Integer getMaxRecords() {
        return this.maxRecords;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((((((((((getAlarmName() == null ? 0 : getAlarmName().hashCode()) + 31) * 31) + (getHistoryItemType() == null ? 0 : getHistoryItemType().hashCode())) * 31) + (getStartDate() == null ? 0 : getStartDate().hashCode())) * 31) + (getEndDate() == null ? 0 : getEndDate().hashCode())) * 31) + (getMaxRecords() == null ? 0 : getMaxRecords().hashCode())) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setAlarmName(String str) {
        this.alarmName = str;
    }

    public void setEndDate(Date date) {
        this.endDate = date;
    }

    public void setHistoryItemType(HistoryItemType historyItemType) {
        this.historyItemType = historyItemType.toString();
    }

    public void setHistoryItemType(String str) {
        this.historyItemType = str;
    }

    public void setMaxRecords(Integer num) {
        this.maxRecords = num;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setStartDate(Date date) {
        this.startDate = date;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAlarmName() != null) {
            sb.append("AlarmName: " + getAlarmName() + ",");
        }
        if (getHistoryItemType() != null) {
            sb.append("HistoryItemType: " + getHistoryItemType() + ",");
        }
        if (getStartDate() != null) {
            sb.append("StartDate: " + getStartDate() + ",");
        }
        if (getEndDate() != null) {
            sb.append("EndDate: " + getEndDate() + ",");
        }
        if (getMaxRecords() != null) {
            sb.append("MaxRecords: " + getMaxRecords() + ",");
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeAlarmHistoryRequest withAlarmName(String str) {
        this.alarmName = str;
        return this;
    }

    public DescribeAlarmHistoryRequest withEndDate(Date date) {
        this.endDate = date;
        return this;
    }

    public DescribeAlarmHistoryRequest withHistoryItemType(HistoryItemType historyItemType) {
        this.historyItemType = historyItemType.toString();
        return this;
    }

    public DescribeAlarmHistoryRequest withHistoryItemType(String str) {
        this.historyItemType = str;
        return this;
    }

    public DescribeAlarmHistoryRequest withMaxRecords(Integer num) {
        this.maxRecords = num;
        return this;
    }

    public DescribeAlarmHistoryRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public DescribeAlarmHistoryRequest withStartDate(Date date) {
        this.startDate = date;
        return this;
    }
}
