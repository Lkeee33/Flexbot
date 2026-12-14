package com.amazon.rabbit.android.updater;

import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.updater.model.DownloadInfo;

/* JADX INFO: loaded from: classes12.dex */
public interface ConfigDownloader {
    DownloadInfo downloadConfig(MetricEvent metricEvent);
}
