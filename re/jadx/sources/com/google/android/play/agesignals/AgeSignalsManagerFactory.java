package com.google.android.play.agesignals;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public class AgeSignalsManagerFactory {
    private AgeSignalsManagerFactory() {
    }

    @NonNull
    public static AgeSignalsManager create(@NonNull Context context) {
        return new zzb(new zzg(context));
    }
}
