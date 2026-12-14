package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public class ApiExceptionUtil {
    @NonNull
    public static ApiException fromStatus(@NonNull Status status) {
        return status.zzc != null ? new ResolvableApiException(status) : new ApiException(status);
    }
}
