package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.rabbit.android.minerva.JourneyMinervaEmitter;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.splitinstall.internal.zzbr;
import com.google.android.play.core.splitinstall.internal.zzbu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzbc {
    private static final com.google.android.play.core.splitinstall.internal.zzu zzb = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallService");
    private static final Intent zzc = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");

    @Nullable
    @VisibleForTesting
    public final com.google.android.play.core.splitinstall.internal.zzaf zza;
    public final String zzd;

    public zzbc(Context context, String str) {
        this.zzd = str;
        if (zzbu.zza(context)) {
            Context contextZza = zzbr.zza(context);
            com.google.android.play.core.splitinstall.internal.zzu zzuVar = zzb;
            Intent intent = zzc;
            zzak zzakVar = new Object() { // from class: com.google.android.play.core.splitinstall.zzak
            };
            this.zza = new com.google.android.play.core.splitinstall.internal.zzaf(contextZza, zzuVar, intent);
        }
    }

    public static Bundle zzb(com.google.android.play.core.splitinstall.internal.zzn zznVar) {
        Bundle bundleZzo = zzo();
        zznVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.play.core.splitinstall.internal.zzp zzpVar : zznVar.zza) {
            Bundle bundle = new Bundle();
            bundle.putInt(MAPWebViewEventHelper.KEY_EVENT_TYPE, zzpVar.zza());
            bundle.putLong(JourneyMinervaEmitter.KEY_EVENT_TIMESTAMP, zzpVar.zzb());
            arrayList.add(bundle);
        }
        bundleZzo.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList));
        return bundleZzo;
    }

    public static /* bridge */ /* synthetic */ ArrayList zzm(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(DeviceInformationInspector.LANGUAGE, str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ ArrayList zzn(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle zzo() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11004);
        return bundle;
    }

    private static Task zzp() {
        zzb.zzb("onError(%d)", -14);
        return Tasks.forException(new SplitInstallException(-14));
    }

    public final Task zzc(int i2) {
        com.google.android.play.core.splitinstall.internal.zzaf zzafVar = this.zza;
        if (zzafVar == null) {
            return zzp();
        }
        zzb.zzd("cancelInstall(%d)", Integer.valueOf(i2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzafVar.zzc().post(new com.google.android.play.core.splitinstall.internal.zzy(zzafVar, taskCompletionSource, taskCompletionSource, new zzas(this, taskCompletionSource, i2, taskCompletionSource)));
        return taskCompletionSource.zza;
    }

    public final Task zzh(int i2) {
        com.google.android.play.core.splitinstall.internal.zzaf zzafVar = this.zza;
        if (zzafVar == null) {
            return zzp();
        }
        zzb.zzd("getSessionState(%d)", Integer.valueOf(i2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzafVar.zzc().post(new com.google.android.play.core.splitinstall.internal.zzy(zzafVar, taskCompletionSource, taskCompletionSource, new zzaq(this, taskCompletionSource, i2, taskCompletionSource)));
        return taskCompletionSource.zza;
    }

    public final Task zzj(ArrayList arrayList, List list, com.google.android.play.core.splitinstall.internal.zzn zznVar) {
        com.google.android.play.core.splitinstall.internal.zzaf zzafVar = this.zza;
        if (zzafVar == null) {
            return zzp();
        }
        zzb.zzd("startInstall(%s,%s)", arrayList, list);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzafVar.zzc().post(new com.google.android.play.core.splitinstall.internal.zzy(zzafVar, taskCompletionSource, taskCompletionSource, new zzal(this, taskCompletionSource, arrayList, list, zznVar, taskCompletionSource)));
        return taskCompletionSource.zza;
    }
}
