package com.google.android.play.core.splitinstall.internal;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public class zzbj {
    public final Object zza;
    public final Field zzb;
    public final Class zzc;

    public zzbj(Object obj, Field field, Class cls) {
        this.zza = obj;
        this.zzb = field;
        this.zzc = cls;
    }

    public final Object zzc() {
        Object obj = this.zza;
        Field field = this.zzb;
        Class cls = this.zzc;
        try {
            return cls.cast(field.get(obj));
        } catch (Exception e2) {
            String name = field.getName();
            String name2 = obj.getClass().getName();
            String name3 = cls.getName();
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Failed to get value of field ", name, " of type ", name2, " on object of type ");
            sbM.append(name3);
            throw new zzbl(sbM.toString(), e2);
        }
    }

    public final void zze(Object obj) {
        Object obj2 = this.zza;
        Field field = this.zzb;
        try {
            field.set(obj2, obj);
        } catch (Exception e2) {
            String name = field.getName();
            String name2 = obj2.getClass().getName();
            String name3 = this.zzc.getName();
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Failed to set value of field ", name, " of type ", name2, " on object of type ");
            sbM.append(name3);
            throw new zzbl(sbM.toString(), e2);
        }
    }
}
