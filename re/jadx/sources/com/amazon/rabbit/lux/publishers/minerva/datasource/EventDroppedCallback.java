package com.amazon.rabbit.lux.publishers.minerva.datasource;

import kotlin.Metadata;

/* JADX INFO: compiled from: LuxMetricStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/datasource/EventDroppedCallback;", "EVENT", "", "onEventDropped", "", "event", "(Ljava/lang/Object;)V", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventDroppedCallback<EVENT> {
    void onEventDropped(EVENT event);
}
