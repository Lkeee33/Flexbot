package com.amazon.lastmile.iot.beacon.detection.data;

import com.amazon.lastmile.iot.beacon.detection.data.BeaconData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes25.dex */
public class BeaconDataTable<T extends BeaconData> {
    private Queue<T> mDataEntries = new LinkedBlockingQueue();
    private int mReadIndex = 0;

    public void addDataEntries(T t2) {
        this.mDataEntries.add(t2);
    }

    public List<T> getDataEntries() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mDataEntries);
        return Collections.unmodifiableList(arrayList);
    }

    public int getReadSize() {
        return this.mReadIndex;
    }

    public void purge() {
        this.mDataEntries.clear();
        this.mReadIndex = 0;
    }

    public List<T> readLatestDataEntries() {
        ArrayList arrayList = new ArrayList();
        Object[] array = this.mDataEntries.toArray();
        for (int i2 = this.mReadIndex; i2 < array.length; i2++) {
            arrayList.add((BeaconData) array[i2]);
        }
        this.mReadIndex = array.length;
        return Collections.unmodifiableList(arrayList);
    }

    public List<T> removeDataEntries(int i2) {
        ArrayList arrayList = new ArrayList();
        if (i2 > this.mReadIndex) {
            return arrayList;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(this.mDataEntries.poll());
        }
        this.mReadIndex -= i2;
        return Collections.unmodifiableList(arrayList);
    }
}
