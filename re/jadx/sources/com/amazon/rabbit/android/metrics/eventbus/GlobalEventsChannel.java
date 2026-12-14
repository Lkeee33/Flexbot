package com.amazon.rabbit.android.metrics.eventbus;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public final class GlobalEventsChannel {

    public static final class GlobalEventBusHolder {
        private static final Bus WORKFLOW_EVENT_BUS = new MainThreadBus();
        private static final Bus SERVICE_CALL_EVENT_BUS = new MainThreadBus();

        private GlobalEventBusHolder() {
        }
    }

    private GlobalEventsChannel() {
    }

    public static void batchRegisterSubscribers(Bus bus, Object... objArr) {
        for (Object obj : objArr) {
            bus.register(obj);
        }
    }

    public static Bus getServiceCallEventBus() {
        return GlobalEventBusHolder.SERVICE_CALL_EVENT_BUS;
    }

    public static Bus getWorkflowEventBus() {
        return GlobalEventBusHolder.WORKFLOW_EVENT_BUS;
    }
}
