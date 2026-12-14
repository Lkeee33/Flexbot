package com.amazon.rabbit.android.messagebroker;

import com.amazon.rabbitmessagebroker.IRabbitMqttManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitMessageBrokerManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/messagebroker/RabbitMessageBrokerManager;", "", "tryConnect", "", "disconnect", "get", "Lcom/amazon/rabbitmessagebroker/IRabbitMqttManager;", "subscribeAll", "setSelectiveSubscriptionEnabled", "enabled", "", "RabbitMessageBrokerIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitMessageBrokerManager {
    void disconnect();

    IRabbitMqttManager get();

    void setSelectiveSubscriptionEnabled(boolean enabled);

    void subscribeAll();

    void tryConnect();
}
