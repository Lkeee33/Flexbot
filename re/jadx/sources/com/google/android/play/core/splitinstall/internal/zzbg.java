package com.google.android.play.core.splitinstall.internal;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzbg implements zzan {
    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void zza(ClassLoader classLoader, HashSet hashSet) {
        zzbd.zzc(classLoader, hashSet);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean zzb(ClassLoader classLoader, File file, File file2, boolean z2) {
        return zzat.zze(classLoader, file, file2, z2, new zzav(), RabbitGeoStudioLaunchContext.PARAM_PATH, new zzbf());
    }
}
