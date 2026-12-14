package com.amazon.switchyard.sdk.core.metrics;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class SwitchYardMetrics {
    private Map<SwitchYardMetricEvent.SwitchYardEventDefinition, SwitchYardEventListener> mEventListeners;
    private SwitchYardEventListener mGlobalEventListeners;

    public interface SwitchYardEventListener {
        void onSwitchYardEvent(SwitchYardMetricEvent switchYardMetricEvent);
    }

    public SwitchYardMetrics(Context context, SwitchYardBaseDimensions switchYardBaseDimensions) {
    }

    public synchronized void deregisterEventListener(SwitchYardMetricEvent.SwitchYardEventDefinition switchYardEventDefinition) {
        if (switchYardEventDefinition != null) {
            Map<SwitchYardMetricEvent.SwitchYardEventDefinition, SwitchYardEventListener> map = this.mEventListeners;
            if (map != null) {
                map.remove(switchYardEventDefinition);
            }
        }
    }

    public synchronized void emitSwitchYardEvent(SwitchYardMetricEvent switchYardMetricEvent) {
        try {
            SwitchYardEventListener switchYardEventListener = this.mGlobalEventListeners;
            if (switchYardEventListener != null) {
                switchYardEventListener.onSwitchYardEvent(switchYardMetricEvent);
            }
            Map<SwitchYardMetricEvent.SwitchYardEventDefinition, SwitchYardEventListener> map = this.mEventListeners;
            if (map != null && map.containsKey(switchYardMetricEvent.getEventDefinition())) {
                this.mEventListeners.get(switchYardMetricEvent.getEventDefinition()).onSwitchYardEvent(switchYardMetricEvent);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void initializeForExistingFactory() {
    }

    public synchronized void registerEventListener(SwitchYardMetricEvent.SwitchYardEventDefinition switchYardEventDefinition, SwitchYardEventListener switchYardEventListener) {
        try {
            if (this.mEventListeners == null) {
                this.mEventListeners = new HashMap();
            }
            if (switchYardEventDefinition != null && switchYardEventListener != null) {
                this.mEventListeners.put(switchYardEventDefinition, switchYardEventListener);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void registerGlobalEventListener(SwitchYardEventListener switchYardEventListener) {
        if (switchYardEventListener != null) {
            this.mGlobalEventListeners = switchYardEventListener;
        }
    }
}
