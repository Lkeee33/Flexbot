package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PutMetricAlarmRequest extends AmazonWebServiceRequest implements Serializable {
    private Boolean actionsEnabled;
    private String alarmDescription;
    private String alarmName;
    private String comparisonOperator;
    private Integer evaluationPeriods;
    private String metricName;
    private String namespace;
    private Integer period;
    private String statistic;
    private Double threshold;
    private String unit;
    private List<String> oKActions = new ArrayList();
    private List<String> alarmActions = new ArrayList();
    private List<String> insufficientDataActions = new ArrayList();
    private List<Dimension> dimensions = new ArrayList();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PutMetricAlarmRequest)) {
            return false;
        }
        PutMetricAlarmRequest putMetricAlarmRequest = (PutMetricAlarmRequest) obj;
        if ((putMetricAlarmRequest.getAlarmName() == null) ^ (getAlarmName() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getAlarmName() != null && !putMetricAlarmRequest.getAlarmName().equals(getAlarmName())) {
            return false;
        }
        if ((putMetricAlarmRequest.getAlarmDescription() == null) ^ (getAlarmDescription() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getAlarmDescription() != null && !putMetricAlarmRequest.getAlarmDescription().equals(getAlarmDescription())) {
            return false;
        }
        if ((putMetricAlarmRequest.getActionsEnabled() == null) ^ (getActionsEnabled() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getActionsEnabled() != null && !putMetricAlarmRequest.getActionsEnabled().equals(getActionsEnabled())) {
            return false;
        }
        if ((putMetricAlarmRequest.getOKActions() == null) ^ (getOKActions() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getOKActions() != null && !putMetricAlarmRequest.getOKActions().equals(getOKActions())) {
            return false;
        }
        if ((putMetricAlarmRequest.getAlarmActions() == null) ^ (getAlarmActions() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getAlarmActions() != null && !putMetricAlarmRequest.getAlarmActions().equals(getAlarmActions())) {
            return false;
        }
        if ((putMetricAlarmRequest.getInsufficientDataActions() == null) ^ (getInsufficientDataActions() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getInsufficientDataActions() != null && !putMetricAlarmRequest.getInsufficientDataActions().equals(getInsufficientDataActions())) {
            return false;
        }
        if ((putMetricAlarmRequest.getMetricName() == null) ^ (getMetricName() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getMetricName() != null && !putMetricAlarmRequest.getMetricName().equals(getMetricName())) {
            return false;
        }
        if ((putMetricAlarmRequest.getNamespace() == null) ^ (getNamespace() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getNamespace() != null && !putMetricAlarmRequest.getNamespace().equals(getNamespace())) {
            return false;
        }
        if ((putMetricAlarmRequest.getStatistic() == null) ^ (getStatistic() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getStatistic() != null && !putMetricAlarmRequest.getStatistic().equals(getStatistic())) {
            return false;
        }
        if ((putMetricAlarmRequest.getDimensions() == null) ^ (getDimensions() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getDimensions() != null && !putMetricAlarmRequest.getDimensions().equals(getDimensions())) {
            return false;
        }
        if ((putMetricAlarmRequest.getPeriod() == null) ^ (getPeriod() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getPeriod() != null && !putMetricAlarmRequest.getPeriod().equals(getPeriod())) {
            return false;
        }
        if ((putMetricAlarmRequest.getUnit() == null) ^ (getUnit() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getUnit() != null && !putMetricAlarmRequest.getUnit().equals(getUnit())) {
            return false;
        }
        if ((putMetricAlarmRequest.getEvaluationPeriods() == null) ^ (getEvaluationPeriods() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getEvaluationPeriods() != null && !putMetricAlarmRequest.getEvaluationPeriods().equals(getEvaluationPeriods())) {
            return false;
        }
        if ((putMetricAlarmRequest.getThreshold() == null) ^ (getThreshold() == null)) {
            return false;
        }
        if (putMetricAlarmRequest.getThreshold() != null && !putMetricAlarmRequest.getThreshold().equals(getThreshold())) {
            return false;
        }
        if ((putMetricAlarmRequest.getComparisonOperator() == null) ^ (getComparisonOperator() == null)) {
            return false;
        }
        return putMetricAlarmRequest.getComparisonOperator() == null || putMetricAlarmRequest.getComparisonOperator().equals(getComparisonOperator());
    }

    public Boolean getActionsEnabled() {
        return this.actionsEnabled;
    }

    public List<String> getAlarmActions() {
        return this.alarmActions;
    }

    public String getAlarmDescription() {
        return this.alarmDescription;
    }

    public String getAlarmName() {
        return this.alarmName;
    }

    public String getComparisonOperator() {
        return this.comparisonOperator;
    }

    public List<Dimension> getDimensions() {
        return this.dimensions;
    }

    public Integer getEvaluationPeriods() {
        return this.evaluationPeriods;
    }

    public List<String> getInsufficientDataActions() {
        return this.insufficientDataActions;
    }

    public String getMetricName() {
        return this.metricName;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public List<String> getOKActions() {
        return this.oKActions;
    }

    public Integer getPeriod() {
        return this.period;
    }

    public String getStatistic() {
        return this.statistic;
    }

    public Double getThreshold() {
        return this.threshold;
    }

    public String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((getAlarmName() == null ? 0 : getAlarmName().hashCode()) + 31) * 31) + (getAlarmDescription() == null ? 0 : getAlarmDescription().hashCode())) * 31) + (getActionsEnabled() == null ? 0 : getActionsEnabled().hashCode())) * 31) + (getOKActions() == null ? 0 : getOKActions().hashCode())) * 31) + (getAlarmActions() == null ? 0 : getAlarmActions().hashCode())) * 31) + (getInsufficientDataActions() == null ? 0 : getInsufficientDataActions().hashCode())) * 31) + (getMetricName() == null ? 0 : getMetricName().hashCode())) * 31) + (getNamespace() == null ? 0 : getNamespace().hashCode())) * 31) + (getStatistic() == null ? 0 : getStatistic().hashCode())) * 31) + (getDimensions() == null ? 0 : getDimensions().hashCode())) * 31) + (getPeriod() == null ? 0 : getPeriod().hashCode())) * 31) + (getUnit() == null ? 0 : getUnit().hashCode())) * 31) + (getEvaluationPeriods() == null ? 0 : getEvaluationPeriods().hashCode())) * 31) + (getThreshold() == null ? 0 : getThreshold().hashCode())) * 31) + (getComparisonOperator() != null ? getComparisonOperator().hashCode() : 0);
    }

    public Boolean isActionsEnabled() {
        return this.actionsEnabled;
    }

    public void setActionsEnabled(Boolean bool) {
        this.actionsEnabled = bool;
    }

    public void setAlarmActions(Collection<String> collection) {
        if (collection == null) {
            this.alarmActions = null;
        } else {
            this.alarmActions = new ArrayList(collection);
        }
    }

    public void setAlarmDescription(String str) {
        this.alarmDescription = str;
    }

    public void setAlarmName(String str) {
        this.alarmName = str;
    }

    public void setComparisonOperator(ComparisonOperator comparisonOperator) {
        this.comparisonOperator = comparisonOperator.toString();
    }

    public void setComparisonOperator(String str) {
        this.comparisonOperator = str;
    }

    public void setDimensions(Collection<Dimension> collection) {
        if (collection == null) {
            this.dimensions = null;
        } else {
            this.dimensions = new ArrayList(collection);
        }
    }

    public void setEvaluationPeriods(Integer num) {
        this.evaluationPeriods = num;
    }

    public void setInsufficientDataActions(Collection<String> collection) {
        if (collection == null) {
            this.insufficientDataActions = null;
        } else {
            this.insufficientDataActions = new ArrayList(collection);
        }
    }

    public void setMetricName(String str) {
        this.metricName = str;
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }

    public void setOKActions(Collection<String> collection) {
        if (collection == null) {
            this.oKActions = null;
        } else {
            this.oKActions = new ArrayList(collection);
        }
    }

    public void setPeriod(Integer num) {
        this.period = num;
    }

    public void setStatistic(Statistic statistic) {
        this.statistic = statistic.toString();
    }

    public void setStatistic(String str) {
        this.statistic = str;
    }

    public void setThreshold(Double d2) {
        this.threshold = d2;
    }

    public void setUnit(StandardUnit standardUnit) {
        this.unit = standardUnit.toString();
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAlarmName() != null) {
            sb.append("AlarmName: " + getAlarmName() + ",");
        }
        if (getAlarmDescription() != null) {
            sb.append("AlarmDescription: " + getAlarmDescription() + ",");
        }
        if (getActionsEnabled() != null) {
            sb.append("ActionsEnabled: " + getActionsEnabled() + ",");
        }
        if (getOKActions() != null) {
            sb.append("OKActions: " + getOKActions() + ",");
        }
        if (getAlarmActions() != null) {
            sb.append("AlarmActions: " + getAlarmActions() + ",");
        }
        if (getInsufficientDataActions() != null) {
            sb.append("InsufficientDataActions: " + getInsufficientDataActions() + ",");
        }
        if (getMetricName() != null) {
            sb.append("MetricName: " + getMetricName() + ",");
        }
        if (getNamespace() != null) {
            sb.append("Namespace: " + getNamespace() + ",");
        }
        if (getStatistic() != null) {
            sb.append("Statistic: " + getStatistic() + ",");
        }
        if (getDimensions() != null) {
            sb.append("Dimensions: " + getDimensions() + ",");
        }
        if (getPeriod() != null) {
            sb.append("Period: " + getPeriod() + ",");
        }
        if (getUnit() != null) {
            sb.append("Unit: " + getUnit() + ",");
        }
        if (getEvaluationPeriods() != null) {
            sb.append("EvaluationPeriods: " + getEvaluationPeriods() + ",");
        }
        if (getThreshold() != null) {
            sb.append("Threshold: " + getThreshold() + ",");
        }
        if (getComparisonOperator() != null) {
            sb.append("ComparisonOperator: " + getComparisonOperator());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PutMetricAlarmRequest withActionsEnabled(Boolean bool) {
        this.actionsEnabled = bool;
        return this;
    }

    public PutMetricAlarmRequest withAlarmActions(Collection<String> collection) {
        setAlarmActions(collection);
        return this;
    }

    public PutMetricAlarmRequest withAlarmActions(String... strArr) {
        if (getAlarmActions() == null) {
            this.alarmActions = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.alarmActions.add(str);
        }
        return this;
    }

    public PutMetricAlarmRequest withAlarmDescription(String str) {
        this.alarmDescription = str;
        return this;
    }

    public PutMetricAlarmRequest withAlarmName(String str) {
        this.alarmName = str;
        return this;
    }

    public PutMetricAlarmRequest withComparisonOperator(ComparisonOperator comparisonOperator) {
        this.comparisonOperator = comparisonOperator.toString();
        return this;
    }

    public PutMetricAlarmRequest withComparisonOperator(String str) {
        this.comparisonOperator = str;
        return this;
    }

    public PutMetricAlarmRequest withDimensions(Collection<Dimension> collection) {
        setDimensions(collection);
        return this;
    }

    public PutMetricAlarmRequest withDimensions(Dimension... dimensionArr) {
        if (getDimensions() == null) {
            this.dimensions = new ArrayList(dimensionArr.length);
        }
        for (Dimension dimension : dimensionArr) {
            this.dimensions.add(dimension);
        }
        return this;
    }

    public PutMetricAlarmRequest withEvaluationPeriods(Integer num) {
        this.evaluationPeriods = num;
        return this;
    }

    public PutMetricAlarmRequest withInsufficientDataActions(Collection<String> collection) {
        setInsufficientDataActions(collection);
        return this;
    }

    public PutMetricAlarmRequest withInsufficientDataActions(String... strArr) {
        if (getInsufficientDataActions() == null) {
            this.insufficientDataActions = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.insufficientDataActions.add(str);
        }
        return this;
    }

    public PutMetricAlarmRequest withMetricName(String str) {
        this.metricName = str;
        return this;
    }

    public PutMetricAlarmRequest withNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public PutMetricAlarmRequest withOKActions(Collection<String> collection) {
        setOKActions(collection);
        return this;
    }

    public PutMetricAlarmRequest withOKActions(String... strArr) {
        if (getOKActions() == null) {
            this.oKActions = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.oKActions.add(str);
        }
        return this;
    }

    public PutMetricAlarmRequest withPeriod(Integer num) {
        this.period = num;
        return this;
    }

    public PutMetricAlarmRequest withStatistic(Statistic statistic) {
        this.statistic = statistic.toString();
        return this;
    }

    public PutMetricAlarmRequest withStatistic(String str) {
        this.statistic = str;
        return this;
    }

    public PutMetricAlarmRequest withThreshold(Double d2) {
        this.threshold = d2;
        return this;
    }

    public PutMetricAlarmRequest withUnit(StandardUnit standardUnit) {
        this.unit = standardUnit.toString();
        return this;
    }

    public PutMetricAlarmRequest withUnit(String str) {
        this.unit = str;
        return this;
    }
}
