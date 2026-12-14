package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class M extends AbstractC3167a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f7591c;

    public M(N n2, Object obj, Object obj2) {
        this.f7591c = n2;
        this.f7589a = obj;
        this.f7590b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.f7589a.equals(entry.getKey()) && this.f7590b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7589a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7590b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f7590b.hashCode() ^ this.f7589a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.f7591c.put(this.f7589a, obj);
        this.f7590b = obj;
        return objPut;
    }
}
