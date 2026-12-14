package com.birbit.android.jobqueue;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes26.dex */
public final class Params {
    public static final long FOREVER = Long.MAX_VALUE;
    public static final long NEVER = Long.MIN_VALUE;
    public final int priority;
    public int requiredNetworkType = 0;
    public String singleId = null;
    public HashSet<String> tags;

    public Params(int i2) {
        this.priority = i2;
    }

    public final void addTags(String... strArr) {
        if (this.tags == null) {
            this.tags = new HashSet<>();
        }
        Collections.addAll(this.tags, strArr);
    }
}
