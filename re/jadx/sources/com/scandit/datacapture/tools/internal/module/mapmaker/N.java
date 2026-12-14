package com.scandit.datacapture.tools.internal.module.mapmaker;

import androidx.collection.SieveCacheKt;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes19.dex */
public final class N extends AbstractMap implements ConcurrentMap, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C3173g f7592j = new C3173g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f7593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f7594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient r[] f7595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7596d = Math.min(4, 65536);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC3171e f7597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient InterfaceC3180n f7598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient C3182p f7599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient C f7600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient C3177k f7601i;

    public N(C3172f c3172f, InterfaceC3180n interfaceC3180n) {
        this.f7597e = (AbstractC3171e) P.a(null, ((u) P.a(c3172f.f7608a, u.f7632a)).a());
        this.f7598f = interfaceC3180n;
        int iMin = Math.min(16, 1073741824);
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        while (i5 < this.f7596d) {
            i4++;
            i5 <<= 1;
        }
        this.f7594b = 32 - i4;
        this.f7593a = i5 - 1;
        this.f7595c = new r[i5];
        int i6 = iMin / i5;
        while (i3 < (i5 * i6 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        while (true) {
            r[] rVarArr = this.f7595c;
            if (i2 >= rVarArr.length) {
                return;
            }
            rVarArr[i2] = this.f7598f.a(this, i3);
            i2++;
        }
    }

    public static ArrayList a(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final int a(Object obj) {
        int iA = this.f7597e.a(obj);
        int i2 = iA + ((iA << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    public final r a(int i2) {
        return this.f7595c[(i2 >>> this.f7594b) & this.f7593a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (r rVar : this.f7595c) {
            if (rVar.f7627b != 0) {
                rVar.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = rVar.f7630e;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    rVar.b();
                    rVar.f7631f.set(0);
                    rVar.f7628c++;
                    rVar.f7627b = 0;
                    rVar.unlock();
                } catch (Throwable th) {
                    rVar.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        r rVarA = a(iA);
        rVarA.getClass();
        try {
            if (rVarA.f7627b == 0) {
                return false;
            }
            InterfaceC3179m interfaceC3179mA = rVarA.a(iA, obj);
            if (interfaceC3179mA != null && interfaceC3179mA.getValue() != null) {
                z2 = true;
            }
            return z2;
        } finally {
            rVarA.d();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object value;
        if (obj != null) {
            r[] rVarArr = this.f7595c;
            long j2 = -1;
            int i2 = 0;
            while (i2 < 3) {
                long j3 = 0;
                for (r rVar : rVarArr) {
                    int i3 = rVar.f7627b;
                    AtomicReferenceArray atomicReferenceArray = rVar.f7630e;
                    for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                        for (InterfaceC3179m interfaceC3179mB = (InterfaceC3179m) atomicReferenceArray.get(i4); interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
                            if (interfaceC3179mB.getKey() != null) {
                                value = interfaceC3179mB.getValue();
                                if (value == null) {
                                    if (rVar.tryLock()) {
                                        try {
                                            rVar.c();
                                            rVar.unlock();
                                        } catch (Throwable th) {
                                            rVar.unlock();
                                            throw th;
                                        }
                                    }
                                }
                                if (value == null && this.f7598f.a().a().b(obj, value)) {
                                    return true;
                                }
                            } else if (rVar.tryLock()) {
                                try {
                                    rVar.c();
                                    rVar.unlock();
                                } catch (Throwable th2) {
                                    rVar.unlock();
                                    throw th2;
                                }
                            }
                            value = null;
                            if (value == null) {
                            }
                        }
                    }
                    j3 += (long) rVar.f7628c;
                }
                if (j3 == j2) {
                    return false;
                }
                i2++;
                j2 = j3;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C3177k c3177k = this.f7601i;
        if (c3177k != null) {
            return c3177k;
        }
        C3177k c3177k2 = new C3177k(this);
        this.f7601i = c3177k2;
        return c3177k2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        r rVarA = a(iA);
        rVarA.getClass();
        try {
            InterfaceC3179m interfaceC3179mA = rVarA.a(iA, obj);
            if (interfaceC3179mA == null) {
                rVarA.d();
                return null;
            }
            Object value = interfaceC3179mA.getValue();
            if (value == null && rVarA.tryLock()) {
                try {
                    rVarA.c();
                    rVarA.unlock();
                } catch (Throwable th) {
                    rVarA.unlock();
                    throw th;
                }
            }
            rVarA.d();
            return value;
        } catch (Throwable th2) {
            rVarA.d();
            throw th2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        r[] rVarArr = this.f7595c;
        long j2 = 0;
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            if (rVarArr[i2].f7627b != 0) {
                return false;
            }
            j2 += (long) rVarArr[i2].f7628c;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            if (rVarArr[i3].f7627b != 0) {
                return false;
            }
            j2 -= (long) rVarArr[i3].f7628c;
        }
        return j2 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C3182p c3182p = this.f7599g;
        if (c3182p != null) {
            return c3182p;
        }
        C3182p c3182p2 = new C3182p(this);
        this.f7599g = c3182p2;
        return c3182p2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return a(iA).a(iA, obj, false, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return a(iA).a(iA, obj, true, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r5.getValue() == null) goto L18;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            int r1 = r8.a(r9)
            com.scandit.datacapture.tools.internal.module.mapmaker.r r8 = r8.a(r1)
            r8.lock()
            r8.e()     // Catch: java.lang.Throwable -> L5e
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r8.f7630e     // Catch: java.lang.Throwable -> L5e
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L5e
            int r3 = r3 + (-1)
            r3 = r3 & r1
            java.lang.Object r4 = r2.get(r3)     // Catch: java.lang.Throwable -> L5e
            com.scandit.datacapture.tools.internal.module.mapmaker.m r4 = (com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m) r4     // Catch: java.lang.Throwable -> L5e
            r5 = r4
        L22:
            if (r5 == 0) goto L65
            java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L5e
            int r7 = r5.c()     // Catch: java.lang.Throwable -> L5e
            if (r7 != r1) goto L60
            if (r6 == 0) goto L60
            com.scandit.datacapture.tools.internal.module.mapmaker.N r7 = r8.f7626a     // Catch: java.lang.Throwable -> L5e
            com.scandit.datacapture.tools.internal.module.mapmaker.e r7 = r7.f7597e     // Catch: java.lang.Throwable -> L5e
            boolean r6 = r7.b(r9, r6)     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            java.lang.Object r9 = r5.getValue()     // Catch: java.lang.Throwable -> L5e
            if (r9 == 0) goto L41
            goto L47
        L41:
            java.lang.Object r1 = r5.getValue()     // Catch: java.lang.Throwable -> L5e
            if (r1 != 0) goto L65
        L47:
            int r0 = r8.f7628c     // Catch: java.lang.Throwable -> L5e
            int r0 = r0 + 1
            r8.f7628c = r0     // Catch: java.lang.Throwable -> L5e
            com.scandit.datacapture.tools.internal.module.mapmaker.m r0 = r8.a(r4, r5)     // Catch: java.lang.Throwable -> L5e
            int r1 = r8.f7627b     // Catch: java.lang.Throwable -> L5e
            int r1 = r1 + (-1)
            r2.set(r3, r0)     // Catch: java.lang.Throwable -> L5e
            r8.f7627b = r1     // Catch: java.lang.Throwable -> L5e
            r8.unlock()
            return r9
        L5e:
            r9 = move-exception
            goto L69
        L60:
            com.scandit.datacapture.tools.internal.module.mapmaker.m r5 = r5.b()     // Catch: java.lang.Throwable -> L5e
            goto L22
        L65:
            r8.unlock()
            return r0
        L69:
            r8.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scandit.datacapture.tools.internal.module.mapmaker.N.remove(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r6.getValue() == null) goto L19;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remove(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L7f
            if (r11 != 0) goto L7
            goto L7f
        L7:
            int r1 = r9.a(r10)
            com.scandit.datacapture.tools.internal.module.mapmaker.r r9 = r9.a(r1)
            r9.lock()
            r9.e()     // Catch: java.lang.Throwable -> L70
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r9.f7630e     // Catch: java.lang.Throwable -> L70
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L70
            r4 = 1
            int r3 = r3 - r4
            r3 = r3 & r1
            java.lang.Object r5 = r2.get(r3)     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.m r5 = (com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m) r5     // Catch: java.lang.Throwable -> L70
            r6 = r5
        L25:
            if (r6 == 0) goto L77
            java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L70
            int r8 = r6.c()     // Catch: java.lang.Throwable -> L70
            if (r8 != r1) goto L72
            if (r7 == 0) goto L72
            com.scandit.datacapture.tools.internal.module.mapmaker.N r8 = r9.f7626a     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.e r8 = r8.f7597e     // Catch: java.lang.Throwable -> L70
            boolean r7 = r8.b(r10, r7)     // Catch: java.lang.Throwable -> L70
            if (r7 == 0) goto L72
            java.lang.Object r10 = r6.getValue()     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.N r1 = r9.f7626a     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.n r1 = r1.f7598f     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.u r1 = r1.a()     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.e r1 = r1.a()     // Catch: java.lang.Throwable -> L70
            boolean r10 = r1.b(r11, r10)     // Catch: java.lang.Throwable -> L70
            if (r10 == 0) goto L55
            r0 = r4
            goto L5b
        L55:
            java.lang.Object r10 = r6.getValue()     // Catch: java.lang.Throwable -> L70
            if (r10 != 0) goto L77
        L5b:
            int r10 = r9.f7628c     // Catch: java.lang.Throwable -> L70
            int r10 = r10 + r4
            r9.f7628c = r10     // Catch: java.lang.Throwable -> L70
            com.scandit.datacapture.tools.internal.module.mapmaker.m r10 = r9.a(r5, r6)     // Catch: java.lang.Throwable -> L70
            int r11 = r9.f7627b     // Catch: java.lang.Throwable -> L70
            int r11 = r11 - r4
            r2.set(r3, r10)     // Catch: java.lang.Throwable -> L70
            r9.f7627b = r11     // Catch: java.lang.Throwable -> L70
            r9.unlock()
            return r0
        L70:
            r10 = move-exception
            goto L7b
        L72:
            com.scandit.datacapture.tools.internal.module.mapmaker.m r6 = r6.b()     // Catch: java.lang.Throwable -> L70
            goto L25
        L77:
            r9.unlock()
            return r0
        L7b:
            r9.unlock()
            throw r10
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scandit.datacapture.tools.internal.module.mapmaker.N.remove(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        r rVarA = a(iA);
        rVarA.lock();
        try {
            rVarA.e();
            AtomicReferenceArray atomicReferenceArray = rVarA.f7630e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            InterfaceC3179m interfaceC3179m = (InterfaceC3179m) atomicReferenceArray.get(length);
            for (InterfaceC3179m interfaceC3179mB = interfaceC3179m; interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
                Object key = interfaceC3179mB.getKey();
                if (interfaceC3179mB.c() == iA && key != null && rVarA.f7626a.f7597e.b(obj, key)) {
                    Object value = interfaceC3179mB.getValue();
                    if (value != null) {
                        rVarA.f7628c++;
                        rVarA.f7626a.f7598f.a(rVarA.f(), interfaceC3179mB, obj2);
                        return value;
                    }
                    if (interfaceC3179mB.getValue() != null) {
                        break;
                    }
                    rVarA.f7628c++;
                    InterfaceC3179m interfaceC3179mA = rVarA.a(interfaceC3179m, interfaceC3179mB);
                    int i2 = rVarA.f7627b - 1;
                    atomicReferenceArray.set(length, interfaceC3179mA);
                    rVarA.f7627b = i2;
                    break;
                }
            }
            return null;
        } finally {
            rVarA.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        r rVarA = a(iA);
        rVarA.lock();
        try {
            rVarA.e();
            AtomicReferenceArray atomicReferenceArray = rVarA.f7630e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            InterfaceC3179m interfaceC3179m = (InterfaceC3179m) atomicReferenceArray.get(length);
            for (InterfaceC3179m interfaceC3179mB = interfaceC3179m; interfaceC3179mB != null; interfaceC3179mB = interfaceC3179mB.b()) {
                Object key = interfaceC3179mB.getKey();
                if (interfaceC3179mB.c() == iA && key != null && rVarA.f7626a.f7597e.b(obj, key)) {
                    Object value = interfaceC3179mB.getValue();
                    if (value != null) {
                        if (!rVarA.f7626a.f7598f.a().a().b(obj2, value)) {
                            break;
                        }
                        rVarA.f7628c++;
                        rVarA.f7626a.f7598f.a(rVarA.f(), interfaceC3179mB, obj3);
                        return true;
                    }
                    if (interfaceC3179mB.getValue() != null) {
                        break;
                    }
                    rVarA.f7628c++;
                    InterfaceC3179m interfaceC3179mA = rVarA.a(interfaceC3179m, interfaceC3179mB);
                    int i2 = rVarA.f7627b - 1;
                    atomicReferenceArray.set(length, interfaceC3179mA);
                    rVarA.f7627b = i2;
                    break;
                }
            }
            return false;
        } finally {
            rVarA.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j2 = 0;
        for (r rVar : this.f7595c) {
            j2 += (long) rVar.f7627b;
        }
        if (j2 > SieveCacheKt.NodeLinkMask) {
            return Integer.MAX_VALUE;
        }
        if (j2 < SieveCacheKt.NodeMetaAndPreviousMask) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C c2 = this.f7600h;
        if (c2 != null) {
            return c2;
        }
        C c3 = new C(this);
        this.f7600h = c3;
        return c3;
    }
}
