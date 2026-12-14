package com.amazonaws.services.cloudwatch.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeAlarmHistoryResult implements Serializable {
    private List<AlarmHistoryItem> alarmHistoryItems = new ArrayList();
    private String nextToken;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeAlarmHistoryResult)) {
            return false;
        }
        DescribeAlarmHistoryResult describeAlarmHistoryResult = (DescribeAlarmHistoryResult) obj;
        if ((describeAlarmHistoryResult.getAlarmHistoryItems() == null) ^ (getAlarmHistoryItems() == null)) {
            return false;
        }
        if (describeAlarmHistoryResult.getAlarmHistoryItems() != null && !describeAlarmHistoryResult.getAlarmHistoryItems().equals(getAlarmHistoryItems())) {
            return false;
        }
        if ((describeAlarmHistoryResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return describeAlarmHistoryResult.getNextToken() == null || describeAlarmHistoryResult.getNextToken().equals(getNextToken());
    }

    public List<AlarmHistoryItem> getAlarmHistoryItems() {
        return this.alarmHistoryItems;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public int hashCode() {
        return (((getAlarmHistoryItems() == null ? 0 : getAlarmHistoryItems().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setAlarmHistoryItems(Collection<AlarmHistoryItem> collection) {
        if (collection == null) {
            this.alarmHistoryItems = null;
        } else {
            this.alarmHistoryItems = new ArrayList(collection);
        }
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAlarmHistoryItems() != null) {
            sb.append("AlarmHistoryItems: " + getAlarmHistoryItems() + ",");
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public DescribeAlarmHistoryResult withAlarmHistoryItems(Collection<AlarmHistoryItem> collection) {
        setAlarmHistoryItems(collection);
        return this;
    }

    public DescribeAlarmHistoryResult withAlarmHistoryItems(AlarmHistoryItem... alarmHistoryItemArr) {
        if (getAlarmHistoryItems() == null) {
            this.alarmHistoryItems = new ArrayList(alarmHistoryItemArr.length);
        }
        for (AlarmHistoryItem alarmHistoryItem : alarmHistoryItemArr) {
            this.alarmHistoryItems.add(alarmHistoryItem);
        }
        return this;
    }

    public DescribeAlarmHistoryResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }
}
