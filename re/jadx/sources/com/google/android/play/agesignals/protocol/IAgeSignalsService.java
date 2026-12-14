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
import com.google.android.play.agesignals.zzf;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public interface IAgeSignalsService extends IInterface {

    /* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
    public static abstract class Stub extends zzb implements IAgeSignalsService {

        /* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
        public static class Proxy extends zza implements IAgeSignalsService {
            @Override // com.google.android.play.agesignals.protocol.IAgeSignalsService
            public final void checkAgeRange(@NonNull String str, @NonNull Bundle bundle, @NonNull zzf zzfVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(this.zzb);
                parcelObtain.writeString(str);
                zzc.zzc(parcelObtain, bundle);
                parcelObtain.writeStrongBinder(zzfVar);
                try {
                    this.zza.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            super("com.google.android.play.agesignals.protocol.IAgeSignalsService");
        }

        @NonNull
        public static IAgeSignalsService asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            return iInterfaceQueryLocalInterface instanceof IAgeSignalsService ? (IAgeSignalsService) iInterfaceQueryLocalInterface : new Proxy(iBinder, "com.google.android.play.agesignals.protocol.IAgeSignalsService");
        }

        @Override // com.google.android.gms.internal.playcore_age_signals.zzb
        public final boolean dispatchTransaction(@NonNull Parcel parcel, int i2) throws RemoteException {
            if (i2 != 1) {
                return false;
            }
            String string = parcel.readString();
            Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            IAgeSignalsServiceCallback iAgeSignalsServiceCallbackAsInterface = IAgeSignalsServiceCallback.Stub.asInterface(parcel.readStrongBinder());
            zzc.zzb(parcel);
            checkAgeRange(string, bundle, (zzf) iAgeSignalsServiceCallbackAsInterface);
            return true;
        }
    }

    void checkAgeRange(@NonNull String str, @NonNull Bundle bundle, @NonNull zzf zzfVar) throws RemoteException;
}
