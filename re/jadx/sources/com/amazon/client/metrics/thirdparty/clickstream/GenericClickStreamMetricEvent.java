package com.amazon.client.metrics.thirdparty.clickstream;

import com.amazon.client.metrics.thirdparty.MetricEvent;
import java.util.Collection;

/* JADX INFO: loaded from: classes23.dex */
public interface GenericClickStreamMetricEvent extends MetricEvent {
    void addClickStreamInfo(ClickStreamInfo clickStreamInfo);

    Collection<ClickStreamInfo> getClickStreamInfo();

    String getRequestId();

    void removeClickStreamInfo(Class<? extends ClickStreamInfo> cls);

    boolean validateMetricEvent();
}
