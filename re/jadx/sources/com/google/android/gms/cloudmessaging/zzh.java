package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zzh implements Runnable {
    public final /* synthetic */ zzm zza;

    @Override // java.lang.Runnable
    public final void run() {
        final zzm zzmVar = this.zza;
        while (true) {
            synchronized (zzmVar) {
                try {
                    if (zzmVar.zza != 2) {
                        return;
                    }
                    if (zzmVar.zzd.isEmpty()) {
                        zzmVar.zzf();
                        return;
                    }
                    final zzp<?> zzpVar = (zzp) zzmVar.zzd.poll();
                    zzmVar.zze.put(zzpVar.zza, zzpVar);
                    zzmVar.zzf.zzc.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzk
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzm zzmVar2 = zzmVar;
                            int i2 = zzpVar.zza;
                            synchronized (zzmVar2) {
                                zzp<?> zzpVar2 = zzmVar2.zze.get(i2);
                                if (zzpVar2 != null) {
                                    StringBuilder sb = new StringBuilder(31);
                                    sb.append("Timing out request: ");
                                    sb.append(i2);
                                    Log.w("MessengerIpcClient", sb.toString());
                                    zzmVar2.zze.remove(i2);
                                    zzpVar2.zzc(new zzq("Timed out waiting for response", null));
                                    zzmVar2.zzf();
                                }
                            }
                        }
                    }, 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        new StringBuilder(String.valueOf(zzpVar).length() + 8);
                    }
                    Context context = zzmVar.zzf.zzb;
                    Messenger messenger = zzmVar.zzb;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = zzpVar.zzc;
                    messageObtain.arg1 = zzpVar.zza;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", zzpVar.zzb());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", zzpVar.zzd);
                    messageObtain.setData(bundle);
                    try {
                        zzn zznVar = zzmVar.zzc;
                        Messenger messenger2 = zznVar.zza;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = zznVar.zzb;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = zzdVar.zza;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e2) {
                        zzmVar.zza(e2.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
