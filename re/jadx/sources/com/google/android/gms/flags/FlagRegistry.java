package com.google.android.gms.flags;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.flags.ModuleDescriptor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class FlagRegistry {
    public final ArrayList zzg = new ArrayList();

    public FlagRegistry() {
        new ArrayList();
        new ArrayList();
    }

    public static void initialize(Context context) {
        zzb zzbVarZzd = Singletons.zzd();
        synchronized (zzbVarZzd) {
            if (zzbVarZzd.zzj) {
                return;
            }
            try {
                zzc zzcVarAsInterface = zzd.asInterface(DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.flags.impl.FlagProviderImpl"));
                zzbVarZzd.zzk = zzcVarAsInterface;
                zzcVarAsInterface.init(ObjectWrapper.wrap(context));
                zzbVarZzd.zzj = true;
            } catch (RemoteException | DynamiteModule.LoadingException e2) {
                Log.w("FlagValueProvider", "Failed to initialize flags module.", e2);
            }
        }
    }
}
