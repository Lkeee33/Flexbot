package io.ktor.utils.io.internal;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RingBufferCapacity.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RingBufferCapacity {
    public static final /* synthetic */ AtomicIntegerFieldUpdater _availableForRead$FU$internal = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_availableForRead$internal");
    public static final /* synthetic */ AtomicIntegerFieldUpdater _availableForWrite$FU$internal = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_availableForWrite$internal");
    static final /* synthetic */ AtomicIntegerFieldUpdater _pendingToFlush$FU = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, "_pendingToFlush");
    public volatile /* synthetic */ int _availableForWrite$internal;
    public final int totalCapacity;
    public volatile /* synthetic */ int _availableForRead$internal = 0;
    volatile /* synthetic */ int _pendingToFlush = 0;

    public RingBufferCapacity(int i2) {
        this.totalCapacity = i2;
        this._availableForWrite$internal = i2;
    }

    public final void completeRead(int i2) {
        int i3;
        int i4;
        do {
            i3 = this._availableForWrite$internal;
            i4 = i3 + i2;
            if (i4 > this.totalCapacity) {
                StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Completed read overflow: ", i3, " + ", i2, " = ");
                sbM.append(i4);
                sbM.append(" > ");
                sbM.append(this.totalCapacity);
                throw new IllegalArgumentException(sbM.toString());
            }
        } while (!_availableForWrite$FU$internal.compareAndSet(this, i3, i4));
    }

    public final void completeWrite(int i2) {
        int i3;
        int i4;
        do {
            i3 = this._pendingToFlush;
            i4 = i3 + i2;
            if (i4 > this.totalCapacity) {
                StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Complete write overflow: ", i3, " + ", i2, " > ");
                sbM.append(this.totalCapacity);
                throw new IllegalArgumentException(sbM.toString());
            }
        } while (!_pendingToFlush$FU.compareAndSet(this, i3, i4));
    }

    public final boolean flush() {
        int andSet = _pendingToFlush$FU.getAndSet(this, 0);
        if (andSet == 0) {
            return this._availableForRead$internal > 0;
        }
        return _availableForRead$FU$internal.addAndGet(this, andSet) > 0;
    }

    public final boolean isFull() {
        return this._availableForWrite$internal == 0;
    }

    public final void resetForRead() {
        this._availableForRead$internal = this.totalCapacity;
        this._availableForWrite$internal = 0;
        this._pendingToFlush = 0;
    }

    public final void resetForWrite() {
        this._availableForRead$internal = 0;
        this._pendingToFlush = 0;
        this._availableForWrite$internal = this.totalCapacity;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RingBufferCapacity[read: ");
        sb.append(this._availableForRead$internal);
        sb.append(", write: ");
        sb.append(this._availableForWrite$internal);
        sb.append(", flush: ");
        sb.append(this._pendingToFlush);
        sb.append(", capacity: ");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.totalCapacity, AbstractJsonLexerKt.END_LIST);
    }

    public final boolean tryLockForRelease() {
        int i2;
        do {
            i2 = this._availableForWrite$internal;
            if (this._pendingToFlush > 0 || this._availableForRead$internal > 0 || i2 != this.totalCapacity) {
                return false;
            }
        } while (!_availableForWrite$FU$internal.compareAndSet(this, i2, 0));
        return true;
    }

    public final int tryReadAtMost(int i2) {
        int i3;
        int iMin;
        do {
            i3 = this._availableForRead$internal;
            iMin = Math.min(i2, i3);
            if (iMin == 0) {
                return 0;
            }
        } while (!_availableForRead$FU$internal.compareAndSet(this, i3, i3 - iMin));
        return Math.min(i2, i3);
    }

    public final boolean tryReadExact(int i2) {
        int i3;
        do {
            i3 = this._availableForRead$internal;
            if (i3 < i2) {
                return false;
            }
        } while (!_availableForRead$FU$internal.compareAndSet(this, i3, i3 - i2));
        return true;
    }

    public final int tryWriteAtMost(int i2) {
        int i3;
        int iMin;
        do {
            i3 = this._availableForWrite$internal;
            iMin = Math.min(i2, i3);
            if (iMin == 0) {
                return 0;
            }
        } while (!_availableForWrite$FU$internal.compareAndSet(this, i3, i3 - iMin));
        return Math.min(i2, i3);
    }

    public final boolean tryWriteExact(int i2) {
        int i3;
        do {
            i3 = this._availableForWrite$internal;
            if (i3 < i2) {
                return false;
            }
        } while (!_availableForWrite$FU$internal.compareAndSet(this, i3, i3 - i2));
        return true;
    }
}
