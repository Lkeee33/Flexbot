package com.amazon.client.metrics.common.internal.android;

import com.amazon.client.metrics.common.DataPointType;
import com.amazon.client.metrics.common.internal.IDataPoint;
import com.amazon.client.metrics.thirdparty.DataPoint;

/* JADX INFO: loaded from: classes23.dex */
public class AndroidDataPoint implements IDataPoint {
    private final DataPoint mDelegateThirdPartyDataPoint;

    public AndroidDataPoint(DataPoint dataPoint) {
        if (dataPoint == null) {
            throw new NullPointerException("Third Party DataPoint may not be null");
        }
        this.mDelegateThirdPartyDataPoint = dataPoint;
    }

    public AndroidDataPoint(String str, String str2, int i2, DataPointType dataPointType) {
        this.mDelegateThirdPartyDataPoint = new DataPoint(str, str2, i2, com.amazon.client.metrics.thirdparty.DataPointType.valueOf(dataPointType.name()));
    }

    public DataPoint getDelegateDataPoint() {
        return this.mDelegateThirdPartyDataPoint;
    }

    @Override // com.amazon.client.metrics.common.internal.IDataPoint
    public String getName() {
        return this.mDelegateThirdPartyDataPoint.getName();
    }

    @Override // com.amazon.client.metrics.common.internal.IDataPoint
    public int getSamples() {
        return this.mDelegateThirdPartyDataPoint.getSamples();
    }

    @Override // com.amazon.client.metrics.common.internal.IDataPoint
    public DataPointType getType() {
        return DataPointType.valueOf(this.mDelegateThirdPartyDataPoint.getType().name());
    }

    @Override // com.amazon.client.metrics.common.internal.IDataPoint
    public String getValue() {
        return this.mDelegateThirdPartyDataPoint.getValue();
    }

    public String toString() {
        return this.mDelegateThirdPartyDataPoint.toString();
    }
}
