package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzfm extends zzfl<zzfy.zze> {
    @Override // com.google.android.gms.internal.vision.zzfl
    public final zzfy.zzf zza(zzfk zzfkVar, zzhf zzhfVar, int i2) {
        return zzfkVar.zztj.get(new zzfk.zza(i2, zzhfVar));
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final Object zza(zzhv zzhvVar, Object obj, zzfk zzfkVar, zzfp zzfpVar, Object obj2) throws IOException {
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        zzfy.zze zzeVar = zzfVar.zzww;
        zzhf zzhfVar = zzfVar.zzwv;
        zzeVar.getClass();
        zzeVar.getClass();
        zzjd zzjdVar = zzeVar.zzwr;
        Object objValueOf = null;
        if (zzjdVar == zzjd.zzach) {
            zzhvVar.zzcr();
            throw null;
        }
        switch (zzfn.zzrr[zzjdVar.ordinal()]) {
            case 1:
                objValueOf = Double.valueOf(zzhvVar.readDouble());
                break;
            case 2:
                objValueOf = Float.valueOf(zzhvVar.readFloat());
                break;
            case 3:
                objValueOf = Long.valueOf(zzhvVar.zzcq());
                break;
            case 4:
                objValueOf = Long.valueOf(zzhvVar.zzcp());
                break;
            case 5:
                objValueOf = Integer.valueOf(zzhvVar.zzcr());
                break;
            case 6:
                objValueOf = Long.valueOf(zzhvVar.zzcs());
                break;
            case 7:
                objValueOf = Integer.valueOf(zzhvVar.zzct());
                break;
            case 8:
                objValueOf = Boolean.valueOf(zzhvVar.zzcu());
                break;
            case 9:
                objValueOf = Integer.valueOf(zzhvVar.zzcx());
                break;
            case 10:
                objValueOf = Integer.valueOf(zzhvVar.zzcz());
                break;
            case 11:
                objValueOf = Long.valueOf(zzhvVar.zzda());
                break;
            case 12:
                objValueOf = Integer.valueOf(zzhvVar.zzdb());
                break;
            case 13:
                objValueOf = Long.valueOf(zzhvVar.zzdc());
                break;
            case 14:
                throw new IllegalStateException("Shouldn't reach here.");
            case 15:
                objValueOf = zzhvVar.zzcw();
                break;
            case 16:
                objValueOf = zzhvVar.readString();
                break;
            case 17:
                objValueOf = zzhvVar.zzb(zzhfVar.getClass(), zzfkVar);
                break;
            case 18:
                objValueOf = zzhvVar.zza(zzhfVar.getClass(), zzfkVar);
                break;
        }
        zzfpVar.zzb(zzeVar, objValueOf);
        return obj2;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final void zza(zzeo zzeoVar, Object obj, zzfk zzfkVar, zzfp<zzfy.zze> zzfpVar) throws IOException {
        byte[] bArr;
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        zzfy zzfyVarZzff = zzfVar.zzwv.zzfa().zzff();
        int size = zzeoVar.size();
        if (size == 0) {
            bArr = zzga.zzxn;
        } else {
            byte[] bArr2 = new byte[size];
            zzeoVar.zza(size, bArr2);
            bArr = bArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray()) {
            throw new IllegalArgumentException("Direct buffers not yet supported");
        }
        zzel zzelVar = new zzel(byteBufferWrap);
        zzhs zzhsVarZzgl = zzhs.zzgl();
        zzhsVarZzgl.getClass();
        zzhsVarZzgl.zzf(zzfyVarZzff.getClass()).zza(zzfyVarZzff, zzelVar, zzfkVar);
        zzfpVar.zza(zzfVar.zzww, zzfyVarZzff);
        if (zzelVar.zzcn() != Integer.MAX_VALUE) {
            throw zzgf.zzfl();
        }
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final void zza(zzhv zzhvVar, Object obj, zzfk zzfkVar, zzfp<zzfy.zze> zzfpVar) throws IOException {
        zzfy.zzf zzfVar = (zzfy.zzf) obj;
        zzfpVar.zza(zzfVar.zzww, zzhvVar.zza(zzfVar.zzwv.getClass(), zzfkVar));
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final void zza(zzjj zzjjVar, Map.Entry<?, ?> entry) throws IOException {
        zzfy.zze zzeVar = (zzfy.zze) entry.getKey();
        zzeVar.getClass();
        switch (zzfn.zzrr[zzeVar.zzwr.ordinal()]) {
            case 1:
                zzhy.zza(202056002, (List<Double>) entry.getValue(), zzjjVar, false);
                break;
            case 2:
                zzhy.zzb(202056002, (List<Float>) entry.getValue(), zzjjVar, false);
                break;
            case 3:
                zzhy.zzc(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 4:
                zzhy.zzd(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 5:
                zzhy.zzh(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 6:
                zzhy.zzf(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 7:
                zzhy.zzk(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 8:
                zzhy.zzn(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 9:
                zzhy.zzi(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 10:
                zzhy.zzl(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 11:
                zzhy.zzg(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 12:
                zzhy.zzj(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 13:
                zzhy.zze(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 14:
                zzhy.zzh(202056002, (List) entry.getValue(), zzjjVar, false);
                break;
            case 15:
                zzhy.zzb(202056002, (List) entry.getValue(), zzjjVar);
                break;
            case 16:
                zzhy.zza(202056002, (List<String>) entry.getValue(), zzjjVar);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    zzhy.zzb(202056002, (List<?>) entry.getValue(), zzjjVar, zzhs.zzgl().zzf(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    zzhy.zza(202056002, (List<?>) entry.getValue(), zzjjVar, zzhs.zzgl().zzf(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final void zza(Map.Entry entry) {
        ((zzfy.zze) entry.getKey()).getClass();
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final zzfp<zzfy.zze> zzc(Object obj) {
        return ((zzfy.zzd) obj).zzwp;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final zzfp<zzfy.zze> zzd(Object obj) {
        zzfy.zzd zzdVar = (zzfy.zzd) obj;
        zzfp<zzfy.zze> zzfpVar = zzdVar.zzwp;
        if (!zzfpVar.zztn) {
            return zzfpVar;
        }
        zzfp<zzfy.zze> zzfpVar2 = (zzfp) zzfpVar.clone();
        zzdVar.zzwp = zzfpVar2;
        return zzfpVar2;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final void zze(Object obj) {
        zzfp<zzfy.zze> zzfpVar = ((zzfy.zzd) obj).zzwp;
        if (zzfpVar.zztn) {
            return;
        }
        zzfpVar.zztm.zzci();
        zzfpVar.zztn = true;
    }

    @Override // com.google.android.gms.internal.vision.zzfl
    public final boolean zze(zzhf zzhfVar) {
        return zzhfVar instanceof zzfy.zzd;
    }
}
