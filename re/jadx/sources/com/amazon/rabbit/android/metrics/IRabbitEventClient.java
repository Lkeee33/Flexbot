package com.amazon.rabbit.android.metrics;

import com.amazon.rabbitmobilemetrics.keys.EventNames;

/* JADX INFO: loaded from: classes28.dex */
public interface IRabbitEventClient {
    IRabbitEvent create(EventNames eventNames);

    void record(IRabbitEvent iRabbitEvent);

    void submitEvents();
}
