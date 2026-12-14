package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.R$string;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class StringResourceValueReader {
    public final Resources zza;
    public final String zzb;

    public StringResourceValueReader(@NonNull Context context) {
        Preconditions.checkNotNull(context);
        Resources resources = context.getResources();
        this.zza = resources;
        this.zzb = resources.getResourcePackageName(R$string.common_google_play_services_unknown_issue);
    }

    @Nullable
    public final String getString(@NonNull String str) {
        Resources resources = this.zza;
        int identifier = resources.getIdentifier(str, "string", this.zzb);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
