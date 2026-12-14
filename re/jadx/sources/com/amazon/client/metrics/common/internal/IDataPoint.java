package com.amazon.client.metrics.common.internal;

import com.amazon.client.metrics.common.DataPointType;

/* JADX INFO: loaded from: classes23.dex */
public interface IDataPoint {
    String getName();

    int getSamples();

    DataPointType getType();

    String getValue();
}
