package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class ah implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f3297a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile al f3298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f3299c;

    public static al b(al alVar) {
        if (alVar instanceof ah) {
            return alVar;
        }
        ah ahVar = new ah();
        ahVar.f3299c = f3297a;
        ahVar.f3298b = alVar;
        return ahVar;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final Object a() {
        Object objA;
        Object obj = this.f3299c;
        Object obj2 = f3297a;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.f3299c;
                if (objA == obj2) {
                    objA = this.f3298b.a();
                    Object obj3 = this.f3299c;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.f3299c = objA;
                    this.f3298b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
