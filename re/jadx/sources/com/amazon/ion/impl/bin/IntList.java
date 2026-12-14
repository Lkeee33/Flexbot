package com.amazon.ion.impl.bin;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes24.dex */
public class IntList {
    public static final int DEFAULT_INITIAL_CAPACITY = 8;
    private static final int GROWTH_MULTIPLIER = 2;
    private int[] data;
    private int numberOfValues;

    public IntList() {
        this(8);
    }

    public IntList(int i2) {
        this.data = new int[i2];
        this.numberOfValues = 0;
    }

    public IntList(IntList intList) {
        int i2 = intList.numberOfValues;
        this.numberOfValues = i2;
        int[] iArr = new int[intList.data.length];
        this.data = iArr;
        System.arraycopy(intList.data, 0, iArr, 0, i2);
    }

    private void grow() {
        int[] iArr = this.data;
        int[] iArr2 = new int[iArr.length * 2];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        this.data = iArr2;
    }

    public void add(int i2) {
        if (this.numberOfValues == this.data.length) {
            grow();
        }
        int[] iArr = this.data;
        int i3 = this.numberOfValues;
        iArr[i3] = i2;
        this.numberOfValues = i3 + 1;
    }

    public void clear() {
        this.numberOfValues = 0;
    }

    public int get(int i2) {
        if (i2 >= 0 && i2 < this.numberOfValues) {
            return this.data[i2];
        }
        throw new IndexOutOfBoundsException(ExifInterface$$ExternalSyntheticOutline0.m(" values.", this.numberOfValues, Recorder$$ExternalSyntheticLambda17.m(i2, "Invalid index ", " requested from IntList with ")));
    }

    public boolean isEmpty() {
        return this.numberOfValues == 0;
    }

    public int size() {
        return this.numberOfValues;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IntList{data=[");
        if (this.numberOfValues > 0) {
            for (int i2 = 0; i2 < this.numberOfValues; i2++) {
                sb.append(this.data[i2]);
                sb.append(",");
            }
        }
        sb.append("]}");
        return sb.toString();
    }
}
