package com.google.android.play.core.splitinstall;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class SplitInstallException extends ApiException {
    public SplitInstallException(int i2) {
        super(new Status(i2, String.format("Split Install Error(%d): %s", Integer.valueOf(i2), com.google.android.play.core.splitinstall.model.zza.zzb(i2)), null, null));
        if (i2 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
