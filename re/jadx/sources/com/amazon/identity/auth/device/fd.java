package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class fd<T> implements pa<fd<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f1591a;

    public fd(T t2) {
        this.f1591a = t2;
    }

    @Override // com.amazon.identity.auth.device.pa
    public final pa a() {
        try {
            return new fd(x5.a(this.f1591a));
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final T b() {
        return this.f1591a;
    }
}
