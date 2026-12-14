package com.amazon.client.metrics.common.configuration.internal;

import com.amazon.client.metrics.common.configuration.BatchQueueType;

/* JADX INFO: loaded from: classes23.dex */
public interface IBatchQueueConfiguration {
    BatchQueueType getBatchQueueType();

    String getDirectoryPrefix();
}
