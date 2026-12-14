package com.google.common.cache;

import com.facebook.hermes.intl.Constants;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes12.dex */
public abstract class Striped64 extends Number {
    private static final long BASE_OFFSET;
    private static final long BUSY_OFFSET;
    private static final Unsafe UNSAFE;
    public volatile transient long base;
    public volatile transient int busy;
    public volatile transient Cell[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    public static final class Cell {
        private static final Unsafe UNSAFE;
        private static final long VALUE_OFFSET;
        public volatile long value;

        static {
            try {
                Unsafe unsafe = Striped64.getUnsafe();
                UNSAFE = unsafe;
                VALUE_OFFSET = unsafe.objectFieldOffset(Cell.class.getDeclaredField("value"));
            } catch (Exception e2) {
                throw new Error(e2);
            }
        }

        public Cell(long j2) {
            this.value = j2;
        }

        public final boolean cas(long j2, long j3) {
            return UNSAFE.compareAndSwapLong(this, VALUE_OFFSET, j2, j3);
        }
    }

    static {
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            BASE_OFFSET = unsafe.objectFieldOffset(Striped64.class.getDeclaredField(Constants.SENSITIVITY_BASE));
            BUSY_OFFSET = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e2) {
            throw new Error(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
                /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
                public static Unsafe run2() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }

                @Override // java.security.PrivilegedExceptionAction
                public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                    return run2();
                }
            });
        }
    }

    public final boolean casBase(long j2, long j3) {
        return UNSAFE.compareAndSwapLong(this, BASE_OFFSET, j2, j3);
    }

    public final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, BUSY_OFFSET, 0, 1);
    }
}
