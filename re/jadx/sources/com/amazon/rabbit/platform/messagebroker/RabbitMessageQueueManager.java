package com.amazon.rabbit.platform.messagebroker;

import androidx.annotation.WorkerThread;
import com.amazon.rabbitmessagebroker.IRabbitMqttManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitMessageQueueManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH'¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagebroker/RabbitMessageQueueManager;", "Lcom/amazon/rabbitmessagebroker/IRabbitMqttManager$CallbackIsReady;", "Lcom/amazon/rabbitmessagebroker/IRabbitMqttManager$CallbackOnMessageArrived;", "setBroker", "", "broker", "Lcom/amazon/rabbitmessagebroker/IRabbitMqttManager;", "start", "clear", "", "stop", "syncAll", "timeoutSec", "", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitMessageQueueManager extends IRabbitMqttManager.CallbackIsReady, IRabbitMqttManager.CallbackOnMessageArrived {

    /* JADX INFO: compiled from: RabbitMessageQueueManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void start$default(RabbitMessageQueueManager rabbitMessageQueueManager, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        rabbitMessageQueueManager.start(z2);
    }

    static /* synthetic */ void stop$default(RabbitMessageQueueManager rabbitMessageQueueManager, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        rabbitMessageQueueManager.stop(z2);
    }

    void setBroker(IRabbitMqttManager broker);

    void start(boolean clear);

    void stop(boolean clear);

    @WorkerThread
    void syncAll(int timeoutSec);
}
