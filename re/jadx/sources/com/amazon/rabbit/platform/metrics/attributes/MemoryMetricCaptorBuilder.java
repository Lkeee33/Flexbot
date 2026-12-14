package com.amazon.rabbit.platform.metrics.attributes;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.metrics.device.MemoryStatsManager;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryMetricCaptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/attributes/MemoryMetricCaptorBuilder;", "Lcom/amazon/rabbit/platform/metrics/attributes/MetricAttributeCaptorBuilder;", "<init>", "()V", "memoryStatsManager", "Lcom/amazon/rabbit/platform/metrics/device/MemoryStatsManager;", "getMemoryStatsManager$RabbitPlatformIntegration_Android_release", "()Lcom/amazon/rabbit/platform/metrics/device/MemoryStatsManager;", "setMemoryStatsManager$RabbitPlatformIntegration_Android_release", "(Lcom/amazon/rabbit/platform/metrics/device/MemoryStatsManager;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/platform/metrics/attributes/MemoryMetricCaptor;", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MemoryMetricCaptorBuilder implements MetricAttributeCaptorBuilder {

    @Inject
    public MemoryStatsManager memoryStatsManager;

    public MemoryMetricCaptorBuilder() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.metrics.attributes.MetricAttributeCaptorBuilder
    public MemoryMetricCaptor build() {
        return new MemoryMetricCaptor(getMemoryStatsManager$RabbitPlatformIntegration_Android_release());
    }

    public final MemoryStatsManager getMemoryStatsManager$RabbitPlatformIntegration_Android_release() {
        MemoryStatsManager memoryStatsManager = this.memoryStatsManager;
        if (memoryStatsManager != null) {
            return memoryStatsManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("memoryStatsManager");
        return null;
    }

    public final void setMemoryStatsManager$RabbitPlatformIntegration_Android_release(MemoryStatsManager memoryStatsManager) {
        Intrinsics.checkNotNullParameter(memoryStatsManager, "<set-?>");
        this.memoryStatsManager = memoryStatsManager;
    }
}
