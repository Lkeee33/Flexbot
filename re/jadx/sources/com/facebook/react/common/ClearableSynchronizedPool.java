package com.facebook.react.common;

import androidx.core.util.Pools;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClearableSynchronizedPool.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/common/ClearableSynchronizedPool;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroidx/core/util/Pools$Pool;", "maxSize", "", "<init>", "(I)V", "pool", "", "[Ljava/lang/Object;", MetricsConfigurationConstants.SIZE_KEY, "acquire", "()Ljava/lang/Object;", "release", "", "instance", "(Ljava/lang/Object;)Z", "clear", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClearableSynchronizedPool<T> implements Pools.Pool<T> {
    private final Object[] pool;
    private int size;

    public ClearableSynchronizedPool(int i2) {
        this.pool = new Object[i2];
    }

    @Override // androidx.core.util.Pools.Pool
    public synchronized T acquire() {
        int i2 = this.size;
        if (i2 == 0) {
            return null;
        }
        int i3 = i2 - 1;
        this.size = i3;
        T t2 = (T) this.pool[i3];
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.pool[i3] = null;
        return t2;
    }

    public final synchronized void clear() {
        try {
            int i2 = this.size;
            for (int i3 = 0; i3 < i2; i3++) {
                this.pool[i3] = null;
            }
            this.size = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.core.util.Pools.Pool
    public synchronized boolean release(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        int i2 = this.size;
        Object[] objArr = this.pool;
        if (i2 == objArr.length) {
            return false;
        }
        objArr[i2] = instance;
        this.size = i2 + 1;
        return true;
    }
}
