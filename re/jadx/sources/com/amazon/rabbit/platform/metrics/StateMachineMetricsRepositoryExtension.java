package com.amazon.rabbit.platform.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.platform.data.StateMachineRepositoryExtension;
import com.amazon.rabbit.platform.data.StateMachineRepositoryExtensionModel;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineMetricsRepositoryExtension.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/StateMachineMetricsRepositoryExtension;", "Lcom/amazon/rabbit/platform/data/StateMachineRepositoryExtension;", "platformEventManager", "Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;", "isM3Enabled", "", "<init>", "(Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;Z)V", "beforeLoad", "", "model", "Lcom/amazon/rabbit/platform/data/StateMachineRepositoryExtensionModel;", "afterLoad", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineMetricsRepositoryExtension implements StateMachineRepositoryExtension {
    private final boolean isM3Enabled;
    private final PlatformEventManager platformEventManager;

    public StateMachineMetricsRepositoryExtension(PlatformEventManager platformEventManager, boolean z2) {
        Intrinsics.checkNotNullParameter(platformEventManager, "platformEventManager");
        this.platformEventManager = platformEventManager;
        this.isM3Enabled = z2;
    }

    @Override // com.amazon.rabbit.platform.data.StateMachineRepositoryExtension
    public void afterLoad(StateMachineRepositoryExtensionModel model) {
        IRabbitEvent orCreateEvent$default;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!this.isM3Enabled || (orCreateEvent$default = PlatformEventManager.getOrCreateEvent$default(this.platformEventManager, model.getLaunchId(), null, 2, null)) == null) {
            return;
        }
        orCreateEvent$default.stopTimer(EventMetrics.WAIT_DURATION);
    }

    @Override // com.amazon.rabbit.platform.data.StateMachineRepositoryExtension
    public void beforeLoad(StateMachineRepositoryExtensionModel model) {
        IRabbitEvent orCreateEvent;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!this.isM3Enabled || (orCreateEvent = this.platformEventManager.getOrCreateEvent(model.getLaunchId(), EventNames.STATE_MACHINE_LAUNCHED)) == null) {
            return;
        }
        orCreateEvent.startTimer(EventMetrics.WAIT_DURATION);
        orCreateEvent.startTimer(EventMetrics.VALIDATION_DURATION);
    }
}
