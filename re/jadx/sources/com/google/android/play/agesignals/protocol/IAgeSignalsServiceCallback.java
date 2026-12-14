package com.google.android.play.agesignals.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.playcore_age_signals.zza;
import com.google.android.gms.internal.playcore_age_signals.zzb;
import com.google.android.gms.internal.playcore_age_signals.zzc;
import com.google.android.gms.internal.playcore_age_signals.zzo;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.agesignals.AgeSignalsException;
import com.google.android.play.agesignals.AgeSignalsResult;
import com.google.android.play.agesignals.zzf;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public interface IAgeSignalsServiceCallback extends IInterface {

    /* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
    public static abstract class Stub extends zzb implements IAgeSignalsServiceCallback {

        /* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
        public static class Proxy extends zza implements IAgeSignalsServiceCallback {
        }

        public Stub() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        }

        @NonNull
        public static IAgeSignalsServiceCallback asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
            return iInterfaceQueryLocalInterface instanceof IAgeSignalsServiceCallback ? (IAgeSignalsServiceCallback) iInterfaceQueryLocalInterface : new Proxy(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsServiceCallback");
        }

        @Override // com.google.android.gms.internal.playcore_age_signals.zzb
        public final boolean dispatchTransaction(@NonNull Parcel parcel, int i2) throws RemoteException {
            if (i2 == 1) {
                Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                zzf zzfVar = (zzf) this;
                zzo zzoVar = zzfVar.zzc.zza;
                TaskCompletionSource taskCompletionSource = zzfVar.zzb;
                zzoVar.zzu(taskCompletionSource);
                zzfVar.zza.zzc("onCompleteCheckAgeSignals", new Object[0]);
                taskCompletionSource.trySetResult(AgeSignalsResult.zza(bundle));
                return true;
            }
            if (i2 != 3) {
                return false;
            }
            Bundle bundle2 = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            zzc.zzb(parcel);
            zzf zzfVar2 = (zzf) this;
            zzo zzoVar2 = zzfVar2.zzc.zza;
            TaskCompletionSource taskCompletionSource2 = zzfVar2.zzb;
            zzoVar2.zzu(taskCompletionSource2);
            int i3 = bundle2.getInt("error.code");
            zzfVar2.zza.zza(Integer.valueOf(i3));
            taskCompletionSource2.trySetException(new AgeSignalsException(i3));
            return true;
        }
    }
}
