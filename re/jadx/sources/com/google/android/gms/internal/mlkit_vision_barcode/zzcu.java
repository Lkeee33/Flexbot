package com.google.android.gms.internal.mlkit_vision_barcode;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazonaws.services.s3.internal.Constants;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class zzcu implements Map, Serializable {
    public transient zzcv zza;
    public transient zzcv zzb;
    public transient zzcn zzc;

    public static zzcu zzc(Object obj, Object obj2) {
        zzby.zzb("optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID);
        return zzdp.zzg(1, new Object[]{"optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        zzcn zzcnVarZza = this.zzc;
        if (zzcnVarZza == null) {
            zzcnVarZza = zza();
            this.zzc = zzcnVarZza;
        }
        return zzcnVarZza.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        zzcv zzcvVar = this.zza;
        if (zzcvVar != null) {
            return zzcvVar;
        }
        zzdm zzdmVarZzd = zzd();
        this.zza = zzdmVarZzd;
        return zzdmVarZzd;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        zzcv zzcvVarZzd = this.zza;
        if (zzcvVarZzd == null) {
            zzcvVarZzd = zzd();
            this.zza = zzcvVarZzd;
        }
        return zzds.zza(zzcvVarZzd);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzcv zzcvVar = this.zzb;
        if (zzcvVar != null) {
            return zzcvVar;
        }
        zzdn zzdnVarZze = zze();
        this.zzb = zzdnVarZze;
        return zzdnVarZze;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzby.zza(size, MetricsConfigurationConstants.SIZE_KEY);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, Constants.GB));
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z2 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z2 = false;
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        zzcn zzcnVar = this.zzc;
        if (zzcnVar != null) {
            return zzcnVar;
        }
        zzdo zzdoVarZza = zza();
        this.zzc = zzdoVarZza;
        return zzdoVarZza;
    }

    public abstract zzdo zza();

    public abstract zzdm zzd();

    public abstract zzdn zze();
}
