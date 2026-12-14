package com.google.android.play.integrity.internal;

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

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3305a;

    public q(String str) {
        this.f3305a = ExternalValue$$ExternalSyntheticOutline0.m("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    private static String e(String str, String str2, @Nullable Object... objArr) {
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

    public final void a(@Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", e(this.f3305a, "Phonesky is not installed.", objArr));
        }
    }

    public final void b(RemoteException remoteException, String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", e(this.f3305a, str, objArr), remoteException);
        }
    }

    public final void c(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", e(this.f3305a, str, objArr));
        }
    }

    public final void d(@Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", e(this.f3305a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
    }
}
