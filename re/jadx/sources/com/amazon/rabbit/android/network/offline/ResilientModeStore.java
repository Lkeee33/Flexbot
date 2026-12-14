package com.amazon.rabbit.android.network.offline;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: ResilientModeStore.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/network/offline/ResilientModeStore;", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "config", "Lcom/amazon/rabbit/android/network/offline/ResilientModeConfiguration;", "load", "clear", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResilientModeStore {
    void clear();

    ResilientModeConfiguration load();

    void save(ResilientModeConfiguration config);
}
