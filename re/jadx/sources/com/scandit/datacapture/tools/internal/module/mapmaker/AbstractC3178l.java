package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3178l implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7617b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f7618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicReferenceArray f7619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3179m f7620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public M f7621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M f7622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ N f7623h;

    public AbstractC3178l(N n2) {
        this.f7623h = n2;
        this.f7616a = n2.f7595c.length - 1;
        a();
    }

    public final void a() {
        this.f7621f = null;
        InterfaceC3179m interfaceC3179m = this.f7620e;
        if (interfaceC3179m != null) {
            this.f7620e = interfaceC3179m.b();
            while (true) {
                InterfaceC3179m interfaceC3179m2 = this.f7620e;
                if (interfaceC3179m2 == null) {
                    break;
                } else if (a(interfaceC3179m2)) {
                    return;
                } else {
                    this.f7620e = this.f7620e.b();
                }
            }
        }
        while (true) {
            int i2 = this.f7617b;
            if (i2 >= 0) {
                AtomicReferenceArray atomicReferenceArray = this.f7619d;
                this.f7617b = i2 - 1;
                InterfaceC3179m interfaceC3179m3 = (InterfaceC3179m) atomicReferenceArray.get(i2);
                this.f7620e = interfaceC3179m3;
                if (interfaceC3179m3 != null) {
                    if (a(interfaceC3179m3)) {
                        return;
                    }
                    InterfaceC3179m interfaceC3179m4 = this.f7620e;
                    if (interfaceC3179m4 != null) {
                        this.f7620e = interfaceC3179m4.b();
                        while (true) {
                            InterfaceC3179m interfaceC3179m5 = this.f7620e;
                            if (interfaceC3179m5 == null) {
                                break;
                            } else if (a(interfaceC3179m5)) {
                                return;
                            } else {
                                this.f7620e = this.f7620e.b();
                            }
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                while (true) {
                    int i3 = this.f7616a;
                    if (i3 < 0) {
                        return;
                    }
                    r[] rVarArr = this.f7623h.f7595c;
                    this.f7616a = i3 - 1;
                    r rVar = rVarArr[i3];
                    this.f7618c = rVar;
                    if (rVar.f7627b != 0) {
                        AtomicReferenceArray atomicReferenceArray2 = this.f7618c.f7630e;
                        this.f7619d = atomicReferenceArray2;
                        this.f7617b = atomicReferenceArray2.length() - 1;
                        while (true) {
                            int i4 = this.f7617b;
                            if (i4 < 0) {
                                break;
                            }
                            AtomicReferenceArray atomicReferenceArray3 = this.f7619d;
                            this.f7617b = i4 - 1;
                            InterfaceC3179m interfaceC3179m6 = (InterfaceC3179m) atomicReferenceArray3.get(i4);
                            this.f7620e = interfaceC3179m6;
                            if (interfaceC3179m6 != null) {
                                if (a(interfaceC3179m6)) {
                                    return;
                                }
                                InterfaceC3179m interfaceC3179m7 = this.f7620e;
                                if (interfaceC3179m7 != null) {
                                    this.f7620e = interfaceC3179m7.b();
                                    while (true) {
                                        InterfaceC3179m interfaceC3179m8 = this.f7620e;
                                        if (interfaceC3179m8 == null) {
                                            break;
                                        } else if (a(interfaceC3179m8)) {
                                            return;
                                        } else {
                                            this.f7620e = this.f7620e.b();
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean a(InterfaceC3179m interfaceC3179m) {
        r rVar;
        N n2 = this.f7623h;
        try {
            Object key = interfaceC3179m.getKey();
            Object value = interfaceC3179m.getKey() == null ? null : interfaceC3179m.getValue();
            if (value == null) {
                return false;
            }
            this.f7621f = new M(n2, key, value);
            return true;
        } finally {
            this.f7618c.d();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7621f != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        M m2 = this.f7622g;
        if (!(m2 != null)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f7623h.remove(m2.f7589a);
        this.f7622g = null;
    }
}
