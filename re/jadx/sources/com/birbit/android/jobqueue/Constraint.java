package com.birbit.android.jobqueue;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes26.dex */
public class Constraint {
    public boolean excludeRunning;
    public int maxNetworkType;
    public long nowInNs;
    public TagConstraint tagConstraint;
    public Long timeLimit;
    public final HashSet tags = new HashSet();
    public final ArrayList excludeGroups = new ArrayList();
    public final ArrayList excludeJobIds = new ArrayList();

    public final void clear() {
        this.maxNetworkType = 2;
        this.tagConstraint = null;
        this.tags.clear();
        this.excludeGroups.clear();
        this.excludeJobIds.clear();
        this.excludeRunning = false;
        this.timeLimit = null;
        this.nowInNs = Long.MIN_VALUE;
    }
}
