package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzo;
import com.google.android.gms.internal.mlkit_common.zzq;
import com.google.android.gms.internal.mlkit_common.zzr;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public abstract class RemoteModel {
    private static final Map zzb = new EnumMap(BaseModel.class);

    @NonNull
    @VisibleForTesting
    public static final Map zza = new EnumMap(BaseModel.class);

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof RemoteModel) && Objects.equal(null, null) && Objects.equal(null, null) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(null, null, null);
    }

    @NonNull
    public final String toString() {
        zzq zzqVarZzb = zzr.zzb("RemoteModel");
        zzqVarZzb.getClass();
        zzo zzoVar = new zzo();
        zzqVarZzb.zzc.zzc = zzoVar;
        zzqVarZzb.zzc = zzoVar;
        zzoVar.zza = "modelName";
        zzo zzoVar2 = new zzo();
        zzqVarZzb.zzc.zzc = zzoVar2;
        zzqVarZzb.zzc = zzoVar2;
        zzoVar2.zza = "baseModel";
        zzo zzoVar3 = new zzo();
        zzqVarZzb.zzc.zzc = zzoVar3;
        zzqVarZzb.zzc = zzoVar3;
        zzoVar3.zza = "modelType";
        return zzqVarZzb.toString();
    }
}
