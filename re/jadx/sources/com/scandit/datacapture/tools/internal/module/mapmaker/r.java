package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes19.dex */
public abstract class r extends ReentrantLock {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f7625g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f7626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f7627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile AtomicReferenceArray f7630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f7631f = new AtomicInteger();

    public r(N n2, int i2) {
        this.f7626a = n2;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i2);
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.f7629d = length;
        if (length == -1) {
            this.f7629d = length + 1;
        }
        this.f7630e = atomicReferenceArray;
    }

    public final InterfaceC3179m a(int i2, Object obj) {
        if (this.f7627b == 0) {
            return null;
        }
        AtomicReferenceArray atomicReferenceArray = this.f7630e;
        for (InterfaceC3179m interfaceC3179mB = (InterfaceC3179m) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i2); interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
            if (interfaceC3179mB.c() == i2) {
                Object key = interfaceC3179mB.getKey();
                if (key != null) {
                    if (this.f7626a.f7597e.b(obj, key)) {
                        return interfaceC3179mB;
                    }
                } else if (tryLock()) {
                    try {
                        c();
                        unlock();
                    } catch (Throwable th) {
                        unlock();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public final InterfaceC3179m a(InterfaceC3179m interfaceC3179m, InterfaceC3179m interfaceC3179m2) {
        int i2 = this.f7627b;
        InterfaceC3179m interfaceC3179mB = interfaceC3179m2.b();
        while (interfaceC3179m != interfaceC3179m2) {
            InterfaceC3179m interfaceC3179mA = this.f7626a.f7598f.a(f(), interfaceC3179m, interfaceC3179mB);
            if (interfaceC3179mA != null) {
                interfaceC3179mB = interfaceC3179mA;
            } else {
                i2--;
            }
            interfaceC3179m = interfaceC3179m.b();
        }
        this.f7627b = i2;
        return interfaceC3179mB;
    }

    public final Object a(int i2, Object obj, boolean z2, Object obj2) {
        lock();
        try {
            e();
            int i3 = this.f7627b + 1;
            if (i3 > this.f7629d) {
                a();
                i3 = this.f7627b + 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f7630e;
            int length = (atomicReferenceArray.length() - 1) & i2;
            InterfaceC3179m interfaceC3179m = (InterfaceC3179m) atomicReferenceArray.get(length);
            for (InterfaceC3179m interfaceC3179mB = interfaceC3179m; interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
                Object key = interfaceC3179mB.getKey();
                if (interfaceC3179mB.c() == i2 && key != null && this.f7626a.f7597e.b(obj, key)) {
                    Object value = interfaceC3179mB.getValue();
                    if (value == null) {
                        this.f7628c++;
                        this.f7626a.f7598f.a(f(), interfaceC3179mB, obj2);
                        this.f7627b = this.f7627b;
                        return null;
                    }
                    if (z2) {
                        return value;
                    }
                    this.f7628c++;
                    this.f7626a.f7598f.a(f(), interfaceC3179mB, obj2);
                    return value;
                }
            }
            this.f7628c++;
            InterfaceC3179m interfaceC3179mA = this.f7626a.f7598f.a(f(), obj, i2, interfaceC3179m);
            this.f7626a.f7598f.a(f(), interfaceC3179mA, obj2);
            atomicReferenceArray.set(length, interfaceC3179mA);
            this.f7627b = i3;
            return null;
        } finally {
            unlock();
        }
    }

    public final void a() {
        AtomicReferenceArray atomicReferenceArray = this.f7630e;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i2 = this.f7627b;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
        this.f7629d = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i3 = 0; i3 < length; i3++) {
            InterfaceC3179m interfaceC3179mB = (InterfaceC3179m) atomicReferenceArray.get(i3);
            if (interfaceC3179mB != null) {
                InterfaceC3179m interfaceC3179mB2 = interfaceC3179mB.b();
                int iC = interfaceC3179mB.c() & length2;
                if (interfaceC3179mB2 == null) {
                    atomicReferenceArray2.set(iC, interfaceC3179mB);
                } else {
                    InterfaceC3179m interfaceC3179m = interfaceC3179mB;
                    while (interfaceC3179mB2 != null) {
                        int iC2 = interfaceC3179mB2.c() & length2;
                        if (iC2 != iC) {
                            interfaceC3179m = interfaceC3179mB2;
                            iC = iC2;
                        }
                        interfaceC3179mB2 = interfaceC3179mB2.b();
                    }
                    atomicReferenceArray2.set(iC, interfaceC3179m);
                    while (interfaceC3179mB != interfaceC3179m) {
                        int iC3 = interfaceC3179mB.c() & length2;
                        InterfaceC3179m interfaceC3179mA = this.f7626a.f7598f.a(f(), interfaceC3179mB, (InterfaceC3179m) atomicReferenceArray2.get(iC3));
                        if (interfaceC3179mA != null) {
                            atomicReferenceArray2.set(iC3, interfaceC3179mA);
                        } else {
                            i2--;
                        }
                        interfaceC3179mB = interfaceC3179mB.b();
                    }
                }
            }
        }
        this.f7630e = atomicReferenceArray2;
        this.f7627b = i2;
    }

    public final void a(ReferenceQueue referenceQueue) {
        int i2 = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            InterfaceC3179m interfaceC3179m = (InterfaceC3179m) objPoll;
            N n2 = this.f7626a;
            n2.getClass();
            int iC = interfaceC3179m.c();
            r rVarA = n2.a(iC);
            rVarA.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = rVarA.f7630e;
                int length = iC & (atomicReferenceArray.length() - 1);
                InterfaceC3179m interfaceC3179m2 = (InterfaceC3179m) atomicReferenceArray.get(length);
                InterfaceC3179m interfaceC3179mB = interfaceC3179m2;
                while (true) {
                    if (interfaceC3179mB == null) {
                        rVarA.unlock();
                        break;
                    }
                    if (interfaceC3179mB == interfaceC3179m) {
                        rVarA.f7628c++;
                        InterfaceC3179m interfaceC3179mA = rVarA.a(interfaceC3179m2, interfaceC3179mB);
                        int i3 = rVarA.f7627b - 1;
                        atomicReferenceArray.set(length, interfaceC3179mA);
                        rVarA.f7627b = i3;
                        rVarA.unlock();
                        break;
                    }
                    interfaceC3179mB = interfaceC3179mB.b();
                }
                i2++;
            } catch (Throwable th) {
                rVarA.unlock();
                throw th;
            }
        } while (i2 != 16);
    }

    public void b() {
    }

    public final void b(ReferenceQueue referenceQueue) {
        int i2 = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            K k2 = (K) objPoll;
            N n2 = this.f7626a;
            n2.getClass();
            InterfaceC3179m interfaceC3179mA = k2.a();
            int iC = interfaceC3179mA.c();
            r rVarA = n2.a(iC);
            Object key = interfaceC3179mA.getKey();
            rVarA.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = rVarA.f7630e;
                int length = (atomicReferenceArray.length() - 1) & iC;
                InterfaceC3179m interfaceC3179m = (InterfaceC3179m) atomicReferenceArray.get(length);
                for (InterfaceC3179m interfaceC3179mB = interfaceC3179m; interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
                    Object key2 = interfaceC3179mB.getKey();
                    if (interfaceC3179mB.c() == iC && key2 != null && rVarA.f7626a.f7597e.b(key, key2)) {
                        if (((J) interfaceC3179mB).a() != k2) {
                            break;
                        }
                        rVarA.f7628c++;
                        InterfaceC3179m interfaceC3179mA2 = rVarA.a(interfaceC3179m, interfaceC3179mB);
                        int i3 = rVarA.f7627b - 1;
                        atomicReferenceArray.set(length, interfaceC3179mA2);
                        rVarA.f7627b = i3;
                        break;
                    }
                }
                rVarA.unlock();
                i2++;
            } catch (Throwable th) {
                rVarA.unlock();
                throw th;
            }
        } while (i2 != 16);
    }

    public void c() {
    }

    public final void d() {
        if ((this.f7631f.incrementAndGet() & 63) == 0) {
            e();
        }
    }

    public final void e() {
        if (tryLock()) {
            try {
                c();
                this.f7631f.set(0);
            } finally {
                unlock();
            }
        }
    }

    public abstract r f();
}
