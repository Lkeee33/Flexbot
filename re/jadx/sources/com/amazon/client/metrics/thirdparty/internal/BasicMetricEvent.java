package com.amazon.client.metrics.thirdparty.internal;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.DataPoint;
import com.amazon.client.metrics.thirdparty.DataPointType;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.client.metrics.thirdparty.MetricEventType;
import com.amazon.client.metrics.thirdparty.MetricsException;
import com.amazon.client.metrics.thirdparty.clickstream.internal.ClickStreamData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes23.dex */
public class BasicMetricEvent implements MetricEvent {
    private static final String ALLOW_RUNNING_TIMERS_KEY = "AllowRunning";
    public static final String ATTRIBUTE_DELIMITER = " ; ";
    private static final String DATAPOINTS_MAP_KEY = "Datapoints";
    private static final String DATAPOINT_DELIMITER = "\t";
    public static final String LIST_DELIMITER = ",";
    private static final String METRIC_EVENT_TYPE_KEY = "Type";
    private static final String PROGRAM_MAP_KEY = "Program";
    private static final String SOURCE_MAP_KEY = "Source";
    private boolean mAllowRunningTimers;
    private boolean mAnonymous;
    protected Map<String, Double> mCounters;
    private MetricEventType mMetricEventType;
    private String mNonAnonymousCustomerId;
    private String mNonAnonymousSessionId;
    private String mProgram;
    private String mSource;
    protected Map<String, String> mStringClickstreamValues;
    protected Map<String, List<String>> mStringDiscreteValues;
    protected Map<String, AggregatingTimer> mTimers;

    /* JADX INFO: renamed from: com.amazon.client.metrics.thirdparty.internal.BasicMetricEvent$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType;

        static {
            int[] iArr = new int[DataPointType.values().length];
            $SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType = iArr;
            try {
                iArr[DataPointType.CT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType[DataPointType.TI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType[DataPointType.DV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType[DataPointType.CK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public BasicMetricEvent(String str, String str2) {
        this(str, str2, MetricEventType.getDefault());
    }

    public BasicMetricEvent(String str, String str2, MetricEventType metricEventType) {
        this(str, str2, metricEventType, false);
    }

    public BasicMetricEvent(String str, String str2, MetricEventType metricEventType, boolean z2) {
        this.mCounters = new HashMap();
        this.mTimers = new HashMap();
        this.mStringDiscreteValues = new HashMap();
        this.mStringClickstreamValues = new HashMap();
        validateString(str);
        validateString(str2);
        this.mProgram = str;
        this.mSource = str2;
        this.mMetricEventType = metricEventType;
        this.mAllowRunningTimers = z2;
    }

    private void addClickStreamData(String str, String str2) {
        validateString(str);
        if (validateStringValue(str2)) {
            this.mStringClickstreamValues.put(str, str2);
        }
    }

    private AggregatingTimer getOrCreateTimer(String str) {
        AggregatingTimer aggregatingTimer = this.mTimers.get(str);
        return aggregatingTimer == null ? new AggregatingTimer(this.mAllowRunningTimers) : aggregatingTimer;
    }

    private String listToString(List<?> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(list.get(0).toString());
        for (int i2 = 1; i2 < list.size(); i2++) {
            sb.append(",");
            sb.append(list.get(i2).toString());
        }
        return sb.toString();
    }

    private void validateString(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Invalid string. Cannot be null or empty");
        }
    }

    private boolean validateStringValue(String str) {
        return (str == null || str.contains(ATTRIBUTE_DELIMITER)) ? false : true;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addCounter(String str, double d2) {
        incrementCounter(str, d2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addDataPoint(DataPoint dataPoint) throws MetricsException {
        DataPointType type = dataPoint.getType();
        try {
            int i2 = AnonymousClass1.$SwitchMap$com$amazon$client$metrics$thirdparty$DataPointType[type.ordinal()];
            if (i2 == 1) {
                addCounter(dataPoint.getName(), Double.parseDouble(dataPoint.getValue()));
                return;
            }
            if (i2 == 2) {
                addTimer(dataPoint.getName(), Double.parseDouble(dataPoint.getValue()), dataPoint.getSamples());
            } else if (i2 == 3) {
                addString(dataPoint.getName(), dataPoint.getValue());
            } else {
                if (i2 != 4) {
                    throw new IllegalArgumentException("Invalid DataPointType");
                }
                addClickStreamData(dataPoint.getName(), dataPoint.getValue());
            }
        } catch (IllegalArgumentException e2) {
            throw new MetricsException("Invalid DataPoint. DataPointType: " + type + ", DataPoint value: " + dataPoint.getValue(), e2);
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addDataPoints(List<DataPoint> list) throws MetricsException {
        Iterator<DataPoint> it = list.iterator();
        int i2 = 0;
        MetricsException e2 = null;
        while (it.hasNext()) {
            try {
                addDataPoint(it.next());
            } catch (MetricsException e3) {
                e2 = e3;
                i2++;
            }
        }
        if (i2 != 0) {
            throw new MetricsException(LocusIdCompat$$ExternalSyntheticOutline0.m(i2, " MetricsExceptions were thrown while adding datapoints"), e2);
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addString(String str, String str2) {
        appendString(str, str2);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addTimer(String str, double d2) {
        addTimer(str, d2, 1);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void addTimer(String str, double d2, int i2) {
        validateString(str);
        AggregatingTimer orCreateTimer = getOrCreateTimer(str);
        orCreateTimer.addTime(d2, i2);
        this.mTimers.put(str, orCreateTimer);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void appendString(String str, String str2) {
        validateString(str);
        if (validateStringValue(str2)) {
            List<String> arrayList = this.mStringDiscreteValues.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(str2);
            this.mStringDiscreteValues.put(str, arrayList);
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void clear() {
        this.mCounters.clear();
        this.mTimers.clear();
        this.mStringDiscreteValues.clear();
    }

    public String convertDataPointToString(DataPoint dataPoint) {
        return dataPoint.getName() + ATTRIBUTE_DELIMITER + dataPoint.getType().toString() + ATTRIBUTE_DELIMITER + dataPoint.getValue() + ATTRIBUTE_DELIMITER + dataPoint.getSamples();
    }

    public DataPoint convertStringToDataPoint(String str) throws IllegalArgumentException {
        String[] strArrSplit = str.split(ATTRIBUTE_DELIMITER);
        if (strArrSplit.length >= 4) {
            return new DataPoint(strArrSplit[0], strArrSplit[2], Integer.valueOf(strArrSplit[3]).intValue(), DataPointType.valueOf(strArrSplit[1]));
        }
        throw new IllegalArgumentException("Not enough parts to the datapoint: ".concat(str));
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public boolean getAnonymous() {
        return this.mAnonymous;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public List<DataPoint> getAsDataPoints() {
        DataPoint dataPoint;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Double> entry : this.mCounters.entrySet()) {
            arrayList.add(new DataPoint(entry.getKey(), Double.toString(entry.getValue().doubleValue()), 1, DataPointType.CT));
        }
        for (Map.Entry<String, AggregatingTimer> entry2 : this.mTimers.entrySet()) {
            try {
                if (entry2.getValue().getSamples() != 0) {
                    if (this.mMetricEventType.equals(MetricEventType.AGGREGATING)) {
                        dataPoint = new DataPoint(entry2.getKey(), Double.toString(entry2.getValue().getElapsedTime()), entry2.getValue().getSamples(), DataPointType.TI);
                    } else {
                        if (!this.mMetricEventType.equals(MetricEventType.AVERAGING)) {
                            throw new IllegalArgumentException("Unknown Metric event type. Metric event type: " + this.mMetricEventType);
                        }
                        dataPoint = new DataPoint(entry2.getKey(), Double.toString(entry2.getValue().getElapsedTime() / ((double) entry2.getValue().getSamples())), 1, DataPointType.TI);
                    }
                    arrayList.add(dataPoint);
                } else if (!this.mAllowRunningTimers || entry2.getValue().numRunningTimers() <= 0) {
                    throw new IllegalStateException("Discarding timer as sample count is 0. Timer name: " + entry2.getKey());
                }
            } catch (IllegalArgumentException | IllegalStateException unused) {
            }
        }
        for (Map.Entry<String, List<String>> entry3 : this.mStringDiscreteValues.entrySet()) {
            boolean z2 = false;
            for (ClickStreamData clickStreamData : ClickStreamData.values()) {
                if (clickStreamData.getName().equals(entry3.getKey()) && !ClickStreamData.isOverrideAllowed(clickStreamData)) {
                    z2 = true;
                }
            }
            if (!z2) {
                arrayList.add(new DataPoint(entry3.getKey(), listToString(entry3.getValue()), 1, DataPointType.DV));
            }
        }
        for (Map.Entry<String, String> entry4 : this.mStringClickstreamValues.entrySet()) {
            arrayList.add(new DataPoint(entry4.getKey(), entry4.getValue(), 1, DataPointType.CK));
        }
        return arrayList;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public MetricEventType getMetricEventType() {
        return this.mMetricEventType;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getNonAnonymousCustomerId() {
        return this.mNonAnonymousCustomerId;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getNonAnonymousSessionId() {
        return this.mNonAnonymousSessionId;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getProgram() {
        return this.mProgram;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public String getSource() {
        return this.mSource;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public boolean hasDataPoints() {
        return getAsDataPoints().size() > 0;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void incrementCounter(String str, double d2) {
        DoubleValidator.validateDouble(d2);
        validateString(str);
        this.mCounters.put(str, Double.valueOf((this.mCounters.containsKey(str) ? this.mCounters.get(str).doubleValue() : 0.0d) + d2));
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeCounter(String str) {
        this.mCounters.remove(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeString(String str) {
        this.mStringDiscreteValues.remove(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void removeTimer(String str) {
        this.mTimers.remove(str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void restoreFromMap(Map<String, String> map) throws IllegalArgumentException {
        if (!map.containsKey(PROGRAM_MAP_KEY) || !map.containsKey("Source") || !map.containsKey(METRIC_EVENT_TYPE_KEY) || !map.containsKey(ALLOW_RUNNING_TIMERS_KEY) || !map.containsKey(DATAPOINTS_MAP_KEY)) {
            throw new IllegalArgumentException("Map doesn't capture a MetricEvent");
        }
        this.mProgram = map.get(PROGRAM_MAP_KEY);
        this.mSource = map.get("Source");
        this.mMetricEventType = MetricEventType.valueOf(map.get(METRIC_EVENT_TYPE_KEY));
        if ("1".equals(map.get(ALLOW_RUNNING_TIMERS_KEY))) {
            this.mAllowRunningTimers = true;
        } else {
            this.mAllowRunningTimers = false;
        }
        String str = map.get(DATAPOINTS_MAP_KEY);
        if ("".equals(str)) {
            return;
        }
        String[] strArrSplit = str.split(DATAPOINT_DELIMITER);
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                addDataPoint(convertStringToDataPoint(strArrSplit[i2]));
            } catch (MetricsException e2) {
                throw new IllegalArgumentException("Unable to restore, invalid datapoint string: " + strArrSplit[i2], e2);
            }
        }
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void saveToMap(Map<String, String> map) {
        map.put(PROGRAM_MAP_KEY, this.mProgram);
        map.put("Source", this.mSource);
        map.put(METRIC_EVENT_TYPE_KEY, this.mMetricEventType.toString());
        map.put(ALLOW_RUNNING_TIMERS_KEY, this.mAllowRunningTimers ? "1" : WebrtcBuildVersion.maint_version);
        StringBuilder sb = new StringBuilder();
        List<DataPoint> asDataPoints = getAsDataPoints();
        for (int i2 = 0; i2 < asDataPoints.size(); i2++) {
            sb.append(convertDataPointToString(asDataPoints.get(i2)));
            sb.append(DATAPOINT_DELIMITER);
        }
        map.put(DATAPOINTS_MAP_KEY, sb.toString());
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setAnonymous(boolean z2) {
        this.mAnonymous = z2;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setClickstreamUserAgent(String str) {
        addString(ClickStreamData.USER_AGENT.getName(), str);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setNonAnonymousCustomerId(String str) {
        this.mNonAnonymousCustomerId = str;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void setNonAnonymousSessionId(String str) {
        this.mNonAnonymousSessionId = str;
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void startTimer(String str) {
        validateString(str);
        AggregatingTimer orCreateTimer = getOrCreateTimer(str);
        orCreateTimer.startTimer();
        this.mTimers.put(str, orCreateTimer);
    }

    @Override // com.amazon.client.metrics.thirdparty.MetricEvent
    public void stopTimer(String str) {
        validateString(str);
        AggregatingTimer aggregatingTimer = this.mTimers.get(str);
        if (aggregatingTimer == null) {
            return;
        }
        aggregatingTimer.stopTimer();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mProgram);
        sb.append(" ");
        sb.append(this.mSource);
        sb.append(" ");
        List<DataPoint> asDataPoints = getAsDataPoints();
        for (int i2 = 0; i2 < asDataPoints.size(); i2++) {
            sb.append(asDataPoints.get(i2).toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
