package com.google.android.gms.internal.clearcut;

import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.UnknownFieldSetSchema;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class zzeh {
    private static final Class<?> zzoh = zzdp();
    private static final zzex<?, ?> zzoi = zzd(false);
    private static final zzex<?, ?> zzoj = zzd(true);
    private static final zzex<?, ?> zzok = new zzez();

    public static int zza(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdc)) {
            int iZze = 0;
            while (i2 < size) {
                iZze += zzbn.zze(list.get(i2).longValue());
                i2++;
            }
            return iZze;
        }
        zzdc zzdcVar = (zzdc) list;
        int iZze2 = 0;
        while (i2 < size) {
            zzdcVar.zzg$4(i2);
            iZze2 += zzbn.zze(zzdcVar.zzlx[i2]);
            i2++;
        }
        return iZze2;
    }

    private static <UT, UB> UB zza(int i2, int i3, UB ub, zzex<UT, UB> zzexVar) {
        if (ub == null) {
            ub = (UB) zzexVar.zzdz();
        }
        zzexVar.zza(i2, i3, ub);
        return ub;
    }

    public static <UT, UB> UB zza(int i2, List<Integer> list, zzck<?> zzckVar, UB ub, zzex<UT, UB> zzexVar) {
        if (zzckVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (zzckVar.zzb(iIntValue) == null) {
                    ub = (UB) zza(i2, iIntValue, ub, zzexVar);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = list.get(i4);
            int iIntValue2 = num.intValue();
            if (zzckVar.zzb(iIntValue2) != null) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                ub = (UB) zza(i2, iIntValue2, ub, zzexVar);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return ub;
    }

    public static void zza(int i2, List<String> list, zzfr zzfrVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!(list instanceof zzcx)) {
            while (i3 < list.size()) {
                zzbnVar.zza(i2, list.get(i3));
                i3++;
            }
            return;
        }
        zzcx zzcxVar = (zzcx) list;
        while (i3 < list.size()) {
            Object raw = zzcxVar.getRaw(i3);
            if (raw instanceof String) {
                zzbnVar.zza(i2, (String) raw);
            } else {
                zzbnVar.zza(i2, (zzbb) raw);
            }
            i3++;
        }
    }

    public static void zza(int i2, List<?> list, zzfr zzfrVar, zzef zzefVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbp zzbpVar = (zzbp) zzfrVar;
        zzbpVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzbpVar.zza(i2, list.get(i3), zzefVar);
        }
    }

    public static void zza(int i2, List<Double> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                double dDoubleValue = list.get(i3).doubleValue();
                zzbnVar.getClass();
                zzbnVar.zzc(i2, Double.doubleToRawLongBits(dDoubleValue));
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzb = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzb += zzbn.zzb(list.get(i4).doubleValue());
        }
        zzbnVar.zzo(iZzb);
        while (i3 < list.size()) {
            zzbnVar.zzd(Double.doubleToRawLongBits(list.get(i3).doubleValue()));
            i3++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static <T, FT extends zzca<FT>> void zza(zzbu<FT> zzbuVar, T t2, T t3) {
        zzei<FieldDescriptorType, Object> zzeiVar;
        zzby<T> zzbyVarZza = zzbuVar.zza(t3);
        if (zzbyVarZza.zzgt.isEmpty()) {
            return;
        }
        zzby<T> zzbyVarZzb = zzbuVar.zzb(t2);
        int i2 = 0;
        while (true) {
            zzeiVar = zzbyVarZza.zzgt;
            if (i2 >= zzeiVar.zzom.size()) {
                break;
            }
            zzbyVarZzb.zzc(zzeiVar.zzak(i2));
            i2++;
        }
        Iterator<T> it = zzeiVar.zzds().iterator();
        while (it.hasNext()) {
            zzbyVarZzb.zzc((Map.Entry) it.next());
        }
    }

    public static <T> void zza(zzdj zzdjVar, T t2, T t3, long j2) {
        zzfd.zza(t2, j2, zzdjVar.zzb(zzfd.zzo(t2, j2), zzfd.zzo(t3, j2)));
    }

    public static <T, UT, UB> void zza(zzex<UT, UB> zzexVar, T t2, T t3) {
        zzexVar.zze(t2, zzexVar.zzg(zzexVar.zzq(t2), zzexVar.zzq(t3)));
    }

    public static int zzb(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdc)) {
            int iZzf = 0;
            while (i2 < size) {
                iZzf += zzbn.zzf(list.get(i2).longValue());
                i2++;
            }
            return iZzf;
        }
        zzdc zzdcVar = (zzdc) list;
        int iZzf2 = 0;
        while (i2 < size) {
            zzdcVar.zzg$4(i2);
            iZzf2 += zzbn.zzf(zzdcVar.zzlx[i2]);
            i2++;
        }
        return iZzf2;
    }

    public static void zzb(int i2, List<zzbb> list, zzfr zzfrVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbp zzbpVar = (zzbp) zzfrVar;
        zzbpVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzbpVar.zzfo.zza(i2, list.get(i3));
        }
    }

    public static void zzb(int i2, List<?> list, zzfr zzfrVar, zzef zzefVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbp zzbpVar = (zzbp) zzfrVar;
        zzbpVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzbpVar.zzb(i2, list.get(i3), zzefVar);
        }
    }

    public static void zzb(int i2, List<Float> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                float fFloatValue = list.get(i3).floatValue();
                zzbnVar.getClass();
                zzbnVar.zzf(i2, Float.floatToRawIntBits(fFloatValue));
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzb = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzb += zzbn.zzb(list.get(i4).floatValue());
        }
        zzbnVar.zzo(iZzb);
        while (i3 < list.size()) {
            zzbnVar.zzq(Float.floatToRawIntBits(list.get(i3).floatValue()));
            i3++;
        }
    }

    public static int zzc(int i2, Object obj, zzef zzefVar) {
        return obj instanceof zzcv ? zzbn.zza(i2, (zzcv) obj) : zzbn.zzb(i2, (zzdo) obj, zzefVar);
    }

    public static int zzc(int i2, List<?> list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i2) * size;
        if (!(list instanceof zzcx)) {
            while (i3 < size) {
                Object obj = list.get(i3);
                iZzr = (obj instanceof zzbb ? zzbn.zzb((zzbb) obj) : zzbn.zzh((String) obj)) + iZzr;
                i3++;
            }
            return iZzr;
        }
        zzcx zzcxVar = (zzcx) list;
        while (i3 < size) {
            Object raw = zzcxVar.getRaw(i3);
            iZzr = (raw instanceof zzbb ? zzbn.zzb((zzbb) raw) : zzbn.zzh((String) raw)) + iZzr;
            i3++;
        }
        return iZzr;
    }

    public static int zzc(int i2, List<?> list, zzef zzefVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            iZzr = (obj instanceof zzcv ? zzbn.zza((zzcv) obj) : zzbn.zzb((zzdo) obj, zzefVar)) + iZzr;
        }
        return iZzr;
    }

    public static int zzc(List<Long> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzdc)) {
            int iZzg = 0;
            while (i2 < size) {
                iZzg += zzbn.zzg(list.get(i2).longValue());
                i2++;
            }
            return iZzg;
        }
        zzdc zzdcVar = (zzdc) list;
        int iZzg2 = 0;
        while (i2 < size) {
            zzdcVar.zzg$4(i2);
            iZzg2 += zzbn.zzg(zzdcVar.zzlx[i2]);
            i2++;
        }
        return iZzg2;
    }

    public static void zzc(int i2, List<Long> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zza(i2, list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZze = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZze += zzbn.zze(list.get(i4).longValue());
        }
        zzbnVar.zzo(iZze);
        while (i3 < list.size()) {
            zzbnVar.zzb(list.get(i3).longValue());
            i3++;
        }
    }

    public static boolean zzc(int i2, int i3, int i4) {
        if (i3 < 40) {
            return true;
        }
        long j2 = ((long) i3) - ((long) i2);
        long j3 = i4;
        return j2 + 10 <= ((j3 + 3) * 3) + ((2 * j3) + 3);
    }

    public static int zzd(int i2, List<zzbb> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i2) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzr += zzbn.zzb(list.get(i3));
        }
        return iZzr;
    }

    public static int zzd(int i2, List<zzdo> list, zzef zzefVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iZzc += zzbn.zzc(i2, list.get(i3), zzefVar);
        }
        return iZzc;
    }

    public static int zzd(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzch)) {
            int iZzx = 0;
            while (i2 < size) {
                iZzx += zzbn.zzx(list.get(i2).intValue());
                i2++;
            }
            return iZzx;
        }
        zzch zzchVar = (zzch) list;
        int iZzx2 = 0;
        while (i2 < size) {
            zzchVar.zzg$3(i2);
            iZzx2 += zzbn.zzx(zzchVar.zzks[i2]);
            i2++;
        }
        return iZzx2;
    }

    private static zzex<?, ?> zzd(boolean z2) {
        try {
            Class<?> clsZzdq = zzdq();
            if (clsZzdq == null) {
                return null;
            }
            return (zzex) clsZzdq.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z2));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzd(int i2, List<Long> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zza(i2, list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzf = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzf += zzbn.zzf(list.get(i4).longValue());
        }
        zzbnVar.zzo(iZzf);
        while (i3 < list.size()) {
            zzbnVar.zzb(list.get(i3).longValue());
            i3++;
        }
    }

    public static boolean zzd(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static zzex<?, ?> zzdm() {
        return zzoi;
    }

    public static zzex<?, ?> zzdn() {
        return zzoj;
    }

    public static zzex<?, ?> zzdo() {
        return zzok;
    }

    private static Class<?> zzdp() {
        return GeneratedMessage.class;
    }

    private static Class<?> zzdq() {
        return UnknownFieldSetSchema.class;
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzch)) {
            int iZzs = 0;
            while (i2 < size) {
                iZzs += zzbn.zzs(list.get(i2).intValue());
                i2++;
            }
            return iZzs;
        }
        zzch zzchVar = (zzch) list;
        int iZzs2 = 0;
        while (i2 < size) {
            zzchVar.zzg$3(i2);
            iZzs2 += zzbn.zzs(zzchVar.zzks[i2]);
            i2++;
        }
        return iZzs2;
    }

    public static void zze(int i2, List<Long> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzb(i2, list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzg = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzg += zzbn.zzg(list.get(i4).longValue());
        }
        zzbnVar.zzo(iZzg);
        while (i3 < list.size()) {
            zzbnVar.zzc(list.get(i3).longValue());
            i3++;
        }
    }

    public static int zzf(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzch)) {
            int iZzt = 0;
            while (i2 < size) {
                iZzt += zzbn.zzt(list.get(i2).intValue());
                i2++;
            }
            return iZzt;
        }
        zzch zzchVar = (zzch) list;
        int iZzt2 = 0;
        while (i2 < size) {
            zzchVar.zzg$3(i2);
            iZzt2 += zzbn.zzt(zzchVar.zzks[i2]);
            i2++;
        }
        return iZzt2;
    }

    public static void zzf(int i2, List<Long> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzc(i2, list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzh = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzh += zzbn.zzh(list.get(i4).longValue());
        }
        zzbnVar.zzo(iZzh);
        while (i3 < list.size()) {
            zzbnVar.zzd(list.get(i3).longValue());
            i3++;
        }
    }

    public static void zzf(Class<?> cls) {
        Class<?> cls2;
        if (!zzcg.class.isAssignableFrom(cls) && (cls2 = zzoh) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzch)) {
            int iZzu = 0;
            while (i2 < size) {
                iZzu += zzbn.zzu(list.get(i2).intValue());
                i2++;
            }
            return iZzu;
        }
        zzch zzchVar = (zzch) list;
        int iZzu2 = 0;
        while (i2 < size) {
            zzchVar.zzg$3(i2);
            iZzu2 += zzbn.zzu(zzchVar.zzks[i2]);
            i2++;
        }
        return iZzu2;
    }

    public static void zzg(int i2, List<Long> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzc(i2, list.get(i3).longValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzi = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzi += zzbn.zzi(list.get(i4).longValue());
        }
        zzbnVar.zzo(iZzi);
        while (i3 < list.size()) {
            zzbnVar.zzd(list.get(i3).longValue());
            i3++;
        }
    }

    public static int zzh(List<?> list) {
        return list.size() << 2;
    }

    public static void zzh(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzc(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzs = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzs += zzbn.zzs(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzs);
        while (i3 < list.size()) {
            zzbnVar.zzn(list.get(i3).intValue());
            i3++;
        }
    }

    public static int zzi(List<?> list) {
        return list.size() << 3;
    }

    public static void zzi(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzd(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzt = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzt += zzbn.zzt(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzt);
        while (i3 < list.size()) {
            zzbnVar.zzo(list.get(i3).intValue());
            i3++;
        }
    }

    public static int zzj(List<?> list) {
        return list.size();
    }

    public static void zzj(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zze(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzu = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzu += zzbn.zzu(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzu);
        while (i3 < list.size()) {
            zzbnVar.zzp(list.get(i3).intValue());
            i3++;
        }
    }

    public static void zzk(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzf(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzv = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzv += zzbn.zzv(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzv);
        while (i3 < list.size()) {
            zzbnVar.zzq(list.get(i3).intValue());
            i3++;
        }
    }

    public static void zzl(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzf(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzw = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzw += zzbn.zzw(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzw);
        while (i3 < list.size()) {
            zzbnVar.zzq(list.get(i3).intValue());
            i3++;
        }
    }

    public static void zzm(int i2, List<Integer> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzc(i2, list.get(i3).intValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzx = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzx += zzbn.zzx(list.get(i4).intValue());
        }
        zzbnVar.zzo(iZzx);
        while (i3 < list.size()) {
            zzbnVar.zzn(list.get(i3).intValue());
            i3++;
        }
    }

    public static void zzn(int i2, List<Boolean> list, zzfr zzfrVar, boolean z2) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzbn zzbnVar = ((zzbp) zzfrVar).zzfo;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                zzbnVar.zzb(i2, list.get(i3).booleanValue());
                i3++;
            }
            return;
        }
        zzbnVar.zzb(i2, 2);
        int iZzb = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iZzb += zzbn.zzb(list.get(i4).booleanValue());
        }
        zzbnVar.zzo(iZzb);
        while (i3 < list.size()) {
            zzbnVar.zza(list.get(i3).booleanValue() ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    public static int zzo(int i2, List<Long> list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * list.size()) + zza(list);
    }

    public static int zzp(int i2, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zzb(list);
    }

    public static int zzq(int i2, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zzc(list);
    }

    public static int zzr(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zzd(list);
    }

    public static int zzs(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zze(list);
    }

    public static int zzt(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zzf(list);
    }

    public static int zzu(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzbn.zzr(i2) * size) + zzg(list);
    }

    public static int zzv(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzbn.zzj(i2, 0) * size;
    }

    public static int zzw(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzbn.zzg(i2, 0L) * size;
    }

    public static int zzx(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzbn.zzc(i2, true) * size;
    }
}
