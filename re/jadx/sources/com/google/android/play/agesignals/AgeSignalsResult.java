package com.google.android.play.agesignals;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Date;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AgeSignalsResult {

    /* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
    public static abstract class Builder {
        @NonNull
        public abstract zzj build();

        @NonNull
        public abstract zzh setUserStatus(@Nullable Integer num);
    }

    @NonNull
    public static Builder builder() {
        return new zzh();
    }

    @NonNull
    public static AgeSignalsResult zza(@NonNull Bundle bundle) {
        if (!bundle.containsKey("user.status")) {
            return builder().build();
        }
        Builder builder = builder();
        builder.setUserStatus(zzb(bundle, "user.status"));
        zzh zzhVar = (zzh) builder;
        zzhVar.zzb = zzb(bundle, "age.range.lower");
        zzhVar.zzc = zzb(bundle, "age.range.upper");
        zzhVar.zzd = bundle.containsKey("most.recent.approval.date") ? new Date(bundle.getLong("most.recent.approval.date")) : null;
        zzhVar.zze = bundle.containsKey("install.id") ? bundle.getString("install.id") : null;
        return builder.build();
    }

    @Nullable
    private static Integer zzb(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return Integer.valueOf(bundle.getInt(str));
        }
        return null;
    }

    @Nullable
    public abstract Integer ageLower();

    @Nullable
    public abstract Integer ageUpper();

    @Nullable
    public abstract String installId();

    @Nullable
    public abstract Date mostRecentApprovalDate();

    @Nullable
    public abstract Integer userStatus();
}
