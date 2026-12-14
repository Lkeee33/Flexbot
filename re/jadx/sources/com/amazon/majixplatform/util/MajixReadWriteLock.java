package com.amazon.majixplatform.util;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MajixReadWriteLock.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\u00012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\f0\u000e¢\u0006\u0002\u0010\u000fJ#\u0010\u0010\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0011\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eJ/\u0010\u0013\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u0001H\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/majixplatform/util/MajixReadWriteLock;", "", "<init>", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "writeLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "kotlin.jvm.PlatformType", "readLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "enterRead", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "enterReadNonNull", "enterWrite", "", "tryEnterRead", "defaultValue", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "tryEnterWrite", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MajixReadWriteLock {
    private ReentrantReadWriteLock lock;
    private final ReentrantReadWriteLock.ReadLock readLock;
    private final ReentrantReadWriteLock.WriteLock writeLock;

    public MajixReadWriteLock() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.writeLock = reentrantReadWriteLock.writeLock();
        this.readLock = this.lock.readLock();
    }

    public final <T> T enterRead(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.readLock.lock();
        try {
            return block.invoke();
        } finally {
            this.readLock.unlock();
        }
    }

    public final <T> T enterReadNonNull(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.readLock.lock();
        try {
            return block.invoke();
        } finally {
            this.readLock.unlock();
        }
    }

    public final Object enterWrite(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.writeLock.lock();
        try {
            block.invoke();
            return Unit.INSTANCE;
        } finally {
            this.writeLock.unlock();
        }
    }

    public final <T> T tryEnterRead(T defaultValue, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return !this.readLock.tryLock() ? defaultValue : (T) enterRead(block);
    }

    public final boolean tryEnterWrite(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.writeLock.tryLock()) {
            return false;
        }
        enterWrite(block);
        return true;
    }
}
