package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class Sequence {
    private final List<SequenceActivity> activities;
    private final String sequenceId;

    public Sequence(String str, List<SequenceActivity> list) {
        this.sequenceId = str;
        this.activities = list;
    }

    public List<SequenceActivity> getActivities() {
        return this.activities;
    }

    public String getSequenceId() {
        return this.sequenceId;
    }

    public String toString() {
        return "Sequence(sequenceId=" + getSequenceId() + ", activities=" + getActivities() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
