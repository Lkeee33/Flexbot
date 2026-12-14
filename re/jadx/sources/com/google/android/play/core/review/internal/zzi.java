package com.google.android.play.core.review.internal;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzi {
    public final String zza;

    public zzi(String str) {
        this.zza = ExternalValue$$ExternalSyntheticOutline0.m("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    private static String zzf(String str, String str2, @Nullable Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = StringUtils$$ExternalSyntheticLambda0.m(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return Exif$$ExternalSyntheticOutline0.m(str, " : ", str2);
    }

    public final void zza(@Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            zzf(this.zza, "Already connected to the service.", objArr);
        }
    }

    public final void zzb(@Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", zzf(this.zza, "Play Store app is either not installed or not the official version", objArr));
        }
    }

    public final void zzc(RemoteException remoteException, String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", zzf(this.zza, str, objArr), remoteException);
        }
    }

    public final void zzd(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", zzf(this.zza, str, objArr));
        }
    }

    public final void zze(@Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", zzf(this.zza, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
    }
}
