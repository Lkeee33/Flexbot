package com.amazon.rabbitkirchhoff.utils;

import androidx.collection.CircularArray;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CircularBuffer.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u0017J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0006\u0010\u001a\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbitkirchhoff/utils/CircularBuffer;", ExifInterface.GPS_DIRECTION_TRUE, "", "maxSize", "", "<init>", "(I)V", "getMaxSize", "()I", "buffer", "Landroidx/collection/CircularArray;", MetricsConfigurationConstants.SIZE_KEY, "getSize", "isEmpty", "", "()Z", "isFull", "add", "", "element", "(Ljava/lang/Object;)V", "get", "index", "(I)Ljava/lang/Object;", "toList", "", "clear", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircularBuffer<T> {
    private final CircularArray<T> buffer = new CircularArray<>(0, 1, null);
    private final int maxSize;

    public CircularBuffer(int i2) {
        this.maxSize = i2;
    }

    public final void add(T element) {
        if (this.buffer.size() >= this.maxSize) {
            this.buffer.popFirst();
        }
        this.buffer.addLast(element);
    }

    public final void clear() {
        this.buffer.clear();
    }

    public final T get(int index) throws IndexOutOfBoundsException {
        return this.buffer.get(index);
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final int getSize() {
        return this.buffer.size();
    }

    public final boolean isEmpty() {
        return this.buffer.isEmpty();
    }

    public final boolean isFull() {
        return this.buffer.size() >= this.maxSize;
    }

    public final List<T> toList() {
        int size = this.buffer.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(this.buffer.get(i2));
        }
        return arrayList;
    }
}
