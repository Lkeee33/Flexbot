package com.google.android.gms.internal.mlkit_common;

import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzag {
    public final Object zza;
    public final Object zzb;
    public final Object zzc;

    public zzag(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zza;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.zzb);
        return new IllegalArgumentException(MetricSchema$$ExternalSyntheticOutline1.m(MetricSchema$$ExternalSyntheticOutline2.m("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.zzc)));
    }
}
