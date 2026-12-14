package com.amazon.rabbit.android.shared.data.preferences;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes11.dex */
public interface TransporterPreferences {
    boolean get(@NonNull TransporterPreference transporterPreference);

    void set(@NonNull TransporterPreference transporterPreference, boolean z2);

    void toggle(@NonNull TransporterPreference transporterPreference);
}
