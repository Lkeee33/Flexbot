package com.amazon.rabbit.returns.business.revy.adolselection.refresh;

import kotlin.Metadata;

/* JADX INFO: compiled from: ForegroundGateway.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ForegroundGateway;", "", "register", "", "listener", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ForegroundGateway$Listener;", "unregister", "Listener", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ForegroundGateway {

    /* JADX INFO: compiled from: ForegroundGateway.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ForegroundGateway$Listener;", "", "onForegrounded", "", "onBackgrounded", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onBackgrounded();

        void onForegrounded();
    }

    void register(Listener listener);

    void unregister();
}
