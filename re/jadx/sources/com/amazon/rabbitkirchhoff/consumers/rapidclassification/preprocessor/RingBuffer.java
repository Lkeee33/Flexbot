package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RingBuffer.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0013\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u0004J\u0016\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0002\u0010\u001fJ\u0006\u0010!\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0016\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RingBuffer;", ExifInterface.GPS_DIRECTION_TRUE, "", MetricsConfigurationConstants.SIZE_KEY, "", "create", "Lkotlin/Function0;", "clear", "Lkotlin/Function1;", "", "<init>", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getSize", "()I", "buffer", "", "[Ljava/lang/Object;", "value", "last", "getLast", "count", "getCount", "current", "getCurrent$annotations", "()V", "getCurrent", "()Ljava/lang/Object;", "advance", "n", "get", "index", "(I)Ljava/lang/Object;", "getOrNull", AttestationMetricValue.FLOW_RESET, "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RingBuffer<T> {
    private final Object[] buffer;
    private final Function1<T, Unit> clear;
    private int count;
    private int last;
    private final int size;

    /* JADX WARN: Multi-variable type inference failed */
    public RingBuffer(int i2, Function0<? extends T> create, Function1<? super T, Unit> clear) {
        Intrinsics.checkNotNullParameter(create, "create");
        Intrinsics.checkNotNullParameter(clear, "clear");
        this.size = i2;
        this.clear = clear;
        Object[] objArr = new Object[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = create.invoke();
        }
        this.buffer = objArr;
    }

    public static /* synthetic */ void advance$default(RingBuffer ringBuffer, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: advance");
        }
        if ((i3 & 1) != 0) {
            i2 = 1;
        }
        ringBuffer.advance(i2);
    }

    public static /* synthetic */ void getCurrent$annotations() {
    }

    public final void advance(int n2) {
        int iMin = Math.min(n2, this.size);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = this.count;
            if (i3 > 0) {
                this.last = (this.last + 1) % this.size;
            }
            if (i3 < this.size) {
                this.count = i3 + 1;
            }
            this.clear.invoke((T) this.buffer[this.last]);
        }
    }

    public final T get(int index) {
        Object[] objArr = this.buffer;
        int i2 = (this.last - this.count) + 1 + index;
        int i3 = this.size;
        return (T) objArr[(i2 + i3) % i3];
    }

    public final int getCount() {
        return this.count;
    }

    public final T getCurrent() {
        return (T) this.buffer[this.last];
    }

    public final int getLast() {
        return this.last;
    }

    public final T getOrNull(int index) {
        if (index < 0 || index >= this.count) {
            return null;
        }
        return get(index);
    }

    public final int getSize() {
        return this.size;
    }

    public final void reset() {
        this.last = 0;
        this.count = 0;
    }
}
