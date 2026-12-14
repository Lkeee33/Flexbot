package com.birbit.android.jobqueue;

import com.birbit.android.jobqueue.timer.SystemTimer;
import com.birbit.android.jobqueue.timer.Timer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes26.dex */
public final class RunningJobSet {
    public ArrayList<String> publicClone;
    public final Timer timer;
    public final TreeSet<String> internalSet = new TreeSet<>();
    public final HashMap groupDelays = new HashMap();
    public long groupDelayTimeout = Long.MAX_VALUE;

    public RunningJobSet(Timer timer) {
        this.timer = timer;
    }

    public final synchronized ArrayList getSafe() {
        try {
            long jNanoTime = ((SystemTimer) this.timer).nanoTime();
            if (this.publicClone == null || jNanoTime > this.groupDelayTimeout) {
                long jLongValue = Long.MAX_VALUE;
                if (this.groupDelays.isEmpty()) {
                    this.publicClone = new ArrayList<>(this.internalSet);
                    this.groupDelayTimeout = Long.MAX_VALUE;
                } else {
                    TreeSet treeSet = new TreeSet((SortedSet) this.internalSet);
                    Iterator it = this.groupDelays.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Long) entry.getValue()).longValue() <= jNanoTime) {
                            it.remove();
                        } else if (!treeSet.contains(entry.getKey())) {
                            treeSet.add(entry.getKey());
                        }
                    }
                    this.publicClone = new ArrayList<>(treeSet);
                    for (Long l2 : this.groupDelays.values()) {
                        if (l2.longValue() < jLongValue) {
                            jLongValue = l2.longValue();
                        }
                    }
                    this.groupDelayTimeout = jLongValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.publicClone;
    }
}
