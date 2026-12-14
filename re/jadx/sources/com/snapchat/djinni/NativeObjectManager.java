package com.snapchat.djinni;

import androidx.navigation.NavType$$ExternalSyntheticOutline0;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes19.dex */
public class NativeObjectManager {
    public final ReferenceQueue<Object> mReferenceQueue;
    public final ConcurrentHashMap<NativeObjectWrapper, Boolean> mReferences;
    public final AnonymousClass1 mThread;

    public static class Holder {
        static final NativeObjectManager instance = new NativeObjectManager(0);

        private Holder() {
        }
    }

    public static class NativeObjectWrapper extends PhantomReference<Object> {
        public final Method mDestroyMethod;
        public final long mNativeRef;

        public NativeObjectWrapper(Object obj, Class<?> cls, long j2, ReferenceQueue<? super Object> referenceQueue) throws NoSuchMethodException {
            super(obj, referenceQueue);
            this.mNativeRef = j2;
            this.mDestroyMethod = cls.getMethod("nativeDestroy", Long.TYPE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.snapchat.djinni.NativeObjectManager$1, java.lang.Thread] */
    private NativeObjectManager() {
        this.mReferenceQueue = new ReferenceQueue<>();
        this.mReferences = new ConcurrentHashMap<>();
        ?? r0 = new Thread() { // from class: com.snapchat.djinni.NativeObjectManager.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                NativeObjectManager nativeObjectManager = NativeObjectManager.this;
                while (true) {
                    try {
                        Reference<? extends Object> referenceRemove = nativeObjectManager.mReferenceQueue.remove();
                        if (referenceRemove == null) {
                            return;
                        }
                        NativeObjectWrapper nativeObjectWrapper = (NativeObjectWrapper) referenceRemove;
                        if (nativeObjectManager.mReferences.remove(nativeObjectWrapper).booleanValue()) {
                            try {
                                nativeObjectWrapper.mDestroyMethod.invoke(null, Long.valueOf(nativeObjectWrapper.mNativeRef));
                            } catch (Exception e2) {
                                System.out.println("Exception in native cleanup: " + e2.getCause());
                            }
                        }
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
            }
        };
        this.mThread = r0;
        r0.setPriority(4);
        r0.start();
    }

    public /* synthetic */ NativeObjectManager(int i2) {
        this();
    }

    public static void register(Object obj, long j2) {
        register(obj, obj.getClass(), j2);
    }

    public static void register(Object obj, Class<?> cls, long j2) {
        Object obj2;
        try {
            NativeObjectManager nativeObjectManager = Holder.instance;
            obj2 = obj;
            try {
                nativeObjectManager.mReferences.put(new NativeObjectWrapper(obj2, cls, j2, nativeObjectManager.mReferenceQueue), Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                throw new RuntimeException(NavType$$ExternalSyntheticOutline0.m(new StringBuilder("failed to register object of type "), obj2, " no static method nativeDestroy() found"));
            }
        } catch (NoSuchMethodException unused2) {
            obj2 = obj;
        }
    }

    public static void stop() {
        Holder.instance.mThread.interrupt();
    }
}
