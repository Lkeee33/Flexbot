package com.amazon.weblab.mobile.service.ratelimiter;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
final class RequestHistory {
    private final LinkedList<RequestEntry> mEntries = new LinkedList<>();
    private final int mMaxSize;

    public RequestHistory(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Size is negative");
        }
        this.mMaxSize = i2;
    }

    public void addEntry(RequestEntry requestEntry) {
        this.mEntries.addLast(requestEntry);
        if (this.mEntries.size() > this.mMaxSize) {
            this.mEntries.removeFirst();
        }
    }

    public List<RequestEntry> getHistoryEntries() {
        return Collections.unmodifiableList(this.mEntries);
    }

    public int getMaxSize() {
        return this.mMaxSize;
    }
}
