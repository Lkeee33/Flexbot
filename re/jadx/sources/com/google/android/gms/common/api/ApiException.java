package com.google.android.gms.common.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public class ApiException extends Exception {

    @NonNull
    @Deprecated
    public final Status mStatus;

    public ApiException(@NonNull Status status) {
        int i2 = status.zza;
        String str = status.zzb;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 2 + String.valueOf(str).length());
        sb.append(i2);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.mStatus = status;
    }
}
