package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgr extends zzgp {
    private static final Class<?> zzyp = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    private zzgr() {
        super(0);
    }

    public /* synthetic */ zzgr(int i2) {
        this();
    }

    private static <L> List<L> zza(Object obj, long j2, int i2) {
        List<L> listZzah;
        List<L> listZzc = zzc(obj, j2);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zzgo) {
                listZzah = new zzgn(i2);
            } else {
                listZzah = ((listZzc instanceof zzhr) && (listZzc instanceof zzge)) ? ((zzge) listZzc).zzah(i2) : new ArrayList<>(i2);
            }
            zziu.zza(obj, j2, listZzah);
            return listZzah;
        }
        if (zzyp.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList = new ArrayList(listZzc.size() + i2);
            arrayList.addAll(listZzc);
            zziu.zza(obj, j2, arrayList);
            return arrayList;
        }
        if (listZzc instanceof zzir) {
            zzgn zzgnVar = new zzgn(listZzc.size() + i2);
            zzgnVar.addAll((zzir) listZzc);
            zziu.zza(obj, j2, zzgnVar);
            return zzgnVar;
        }
        if ((listZzc instanceof zzhr) && (listZzc instanceof zzge)) {
            zzge zzgeVar = (zzge) listZzc;
            if (!zzgeVar.zzch()) {
                zzge zzgeVarZzah = zzgeVar.zzah(listZzc.size() + i2);
                zziu.zza(obj, j2, zzgeVarZzah);
                return zzgeVarZzah;
            }
        }
        return listZzc;
    }

    private static <E> List<E> zzc(Object obj, long j2) {
        return (List) zziu.zzp(obj, j2);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final List zza(long j2, Object obj) {
        return zza(obj, j2, 10);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final void zza(long j2, Object obj, Object obj2) {
        List listZzc = zzc(obj2, j2);
        List listZza = zza(obj, j2, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zziu.zza(obj, j2, listZzc);
    }

    @Override // com.google.android.gms.internal.vision.zzgp
    public final void zzb(long j2, Object obj) {
        Object objUnmodifiableList;
        List list = (List) zziu.zzp(obj, j2);
        if (list instanceof zzgo) {
            objUnmodifiableList = ((zzgo) list).zzfu();
        } else {
            if (zzyp.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzhr) && (list instanceof zzge)) {
                zzge zzgeVar = (zzge) list;
                if (zzgeVar.zzch()) {
                    zzgeVar.zzci();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zziu.zza(obj, j2, objUnmodifiableList);
    }
}
