package com.amazon.weblab.mobile;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes18.dex */
public class ExperimentTriggerEventBus {
    private static final String TAG = "ExperimentTriggerEventBus";
    private static final CopyOnWriteArrayList<Listener> listeners = new CopyOnWriteArrayList<>();

    public interface Listener {
        void onEvent(String str);
    }

    public static void post(String str) {
        Iterator<Listener> it = listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEvent(str);
            } catch (Exception e2) {
                Log.e(TAG, "Failed to trigger listeners", e2);
            }
        }
    }

    public static void subscribe(Listener listener) {
        CopyOnWriteArrayList<Listener> copyOnWriteArrayList = listeners;
        if (copyOnWriteArrayList.contains(listener)) {
            return;
        }
        copyOnWriteArrayList.add(listener);
    }

    public static void unsubscribe(Listener listener) {
        listeners.remove(listener);
    }
}
