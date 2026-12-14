package com.amazon.rabbitmessagebroker;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes17.dex */
public final class RabbitMessageBrokerModule$$ModuleAdapter extends ModuleAdapter<RabbitMessageBrokerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbitmessagebroker.IRabbitMqttManager$Factory"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public RabbitMessageBrokerModule$$ModuleAdapter() {
        super(RabbitMessageBrokerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public RabbitMessageBrokerModule newModule() {
        return new RabbitMessageBrokerModule();
    }
}
