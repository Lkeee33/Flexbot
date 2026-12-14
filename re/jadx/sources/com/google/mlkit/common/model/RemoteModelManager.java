package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class RemoteModelManager {
    public final HashMap zza = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class RemoteModelManagerRegistration {
        public final Provider zzb;

        public RemoteModelManagerRegistration(@NonNull Provider provider) {
            this.zzb = provider;
        }
    }

    public RemoteModelManager(@NonNull Set<RemoteModelManagerRegistration> set) {
        for (RemoteModelManagerRegistration remoteModelManagerRegistration : set) {
            HashMap map = this.zza;
            remoteModelManagerRegistration.getClass();
            map.put(CustomRemoteModel.class, remoteModelManagerRegistration.zzb);
        }
    }

    @NonNull
    public static synchronized RemoteModelManager getInstance() {
        return (RemoteModelManager) MlKitContext.getInstance().get(RemoteModelManager.class);
    }
}
