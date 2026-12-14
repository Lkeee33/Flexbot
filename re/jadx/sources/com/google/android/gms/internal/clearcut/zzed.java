package com.google.android.gms.internal.clearcut;

import a.G$$ExternalSyntheticOutline0;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class zzed {
    public final int flags;
    public final Object[] zzmj;
    public final int zzmk;
    public final int zzml;
    public final int zzmm;
    public final int[] zzms;
    public final zzee zznh;
    public final Class<?> zzni;
    public final int zznj;
    public final int zznk;
    public final int zznm;
    public final int zznn;
    public final int zzno;
    public int zznp;
    public int zznq;
    public int zznr = Integer.MAX_VALUE;
    public int zzns = Integer.MIN_VALUE;
    public int zznx = 0;
    public int zzny;
    public int zznz;
    public int zzoa;
    public int zzob;
    public int zzoc;
    public Field zzod;
    public Object zzoe;
    public Object zzof;
    public Object zzog;

    public zzed(Class<?> cls, String str, Object[] objArr) {
        this.zzni = cls;
        zzee zzeeVar = new zzee(str);
        this.zznh = zzeeVar;
        this.zzmj = objArr;
        this.flags = zzeeVar.next();
        int next = zzeeVar.next();
        this.zznj = next;
        if (next == 0) {
            this.zznk = 0;
            this.zzmk = 0;
            this.zzml = 0;
            this.zznm = 0;
            this.zznn = 0;
            this.zzmm = 0;
            this.zzno = 0;
            this.zzms = null;
            return;
        }
        int next2 = zzeeVar.next();
        this.zznk = next2;
        int next3 = zzeeVar.next();
        this.zzmk = zzeeVar.next();
        this.zzml = zzeeVar.next();
        this.zznn = zzeeVar.next();
        this.zzmm = zzeeVar.next();
        this.zznm = zzeeVar.next();
        this.zzno = zzeeVar.next();
        int next4 = zzeeVar.next();
        this.zzms = next4 != 0 ? new int[next4] : null;
        this.zznp = (next2 << 1) + next3;
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(G$$ExternalSyntheticOutline0.m(sb, " not found. Known fields are ", string));
        }
    }

    public final boolean next() {
        zzee zzeeVar = this.zznh;
        if (zzeeVar.position >= zzeeVar.info.length()) {
            return false;
        }
        this.zzny = zzeeVar.next();
        int next = zzeeVar.next();
        this.zznz = next;
        int i2 = next & 255;
        this.zzoa = i2;
        int i3 = this.zzny;
        if (i3 < this.zznr) {
            this.zznr = i3;
        }
        if (i3 > this.zzns) {
            this.zzns = i3;
        }
        zzcb zzcbVar = zzcb.zziw;
        if (i2 != zzcbVar.id() && this.zzoa >= zzcb.zzhq.id()) {
            zzcb.zziv.id();
        }
        int i4 = this.zznx + 1;
        this.zznx = i4;
        zzeh.zzc(this.zznr, this.zzny, i4);
        int i5 = this.zzny;
        if ((this.zznz & 1024) != 0) {
            int i6 = this.zznq;
            this.zznq = i6 + 1;
            this.zzms[i6] = i5;
        }
        this.zzoe = null;
        this.zzof = null;
        this.zzog = null;
        int i7 = this.zzoa;
        int iId = zzcbVar.id();
        int i8 = this.flags;
        if (i7 > iId) {
            this.zzob = zzeeVar.next();
            if (this.zzoa == zzcb.zzhh.id() + 51 || this.zzoa == zzcb.zzhp.id() + 51) {
                this.zzoe = zzcw();
                return true;
            }
            if (this.zzoa == zzcb.zzhk.id() + 51 && (i8 & 1) == 1) {
                this.zzof = zzcw();
            }
            return true;
        }
        this.zzod = zza(this.zzni, (String) zzcw());
        if ((i8 & 1) == 1 && this.zzoa <= zzcb.zzhp.id()) {
            this.zzoc = zzeeVar.next();
        }
        if (this.zzoa == zzcb.zzhh.id() || this.zzoa == zzcb.zzhp.id()) {
            this.zzoe = this.zzod.getType();
            return true;
        }
        if (this.zzoa == zzcb.zzhz.id() || this.zzoa == zzcb.zziv.id()) {
            this.zzoe = zzcw();
            return true;
        }
        if (this.zzoa == zzcb.zzhk.id() || this.zzoa == zzcb.zzic.id() || this.zzoa == zzcb.zziq.id()) {
            if ((i8 & 1) == 1) {
                this.zzof = zzcw();
            }
            return true;
        }
        if (this.zzoa == zzcbVar.id()) {
            this.zzog = zzcw();
            if ((this.zznz & 2048) != 0) {
                this.zzof = zzcw();
            }
        }
        return true;
    }

    public final Object zzcw() {
        int i2 = this.zznp;
        this.zznp = i2 + 1;
        return this.zzmj[i2];
    }

    public final Field zzdb() {
        int i2 = this.zzob << 1;
        Object[] objArr = this.zzmj;
        Object obj = objArr[i2];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldZza = zza(this.zzni, (String) obj);
        objArr[i2] = fieldZza;
        return fieldZza;
    }

    public final Field zzdc() {
        int i2 = (this.zzob << 1) + 1;
        Object[] objArr = this.zzmj;
        Object obj = objArr[i2];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldZza = zza(this.zzni, (String) obj);
        objArr[i2] = fieldZza;
        return fieldZza;
    }

    public final Field zzdf() {
        int i2 = (this.zzoc / 32) + (this.zznk << 1);
        Object[] objArr = this.zzmj;
        Object obj = objArr[i2];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldZza = zza(this.zzni, (String) obj);
        objArr[i2] = fieldZza;
        return fieldZza;
    }
}
