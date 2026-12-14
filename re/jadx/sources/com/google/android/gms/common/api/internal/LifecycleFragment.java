package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public interface LifecycleFragment {
    void addCallback(@NonNull String str, @NonNull LifecycleCallback lifecycleCallback);

    @Nullable
    LifecycleCallback getCallbackOrNull(@NonNull Class cls, @NonNull String str);

    @Nullable
    Activity getLifecycleActivity();

    void startActivityForResult(@NonNull Intent intent, int i2);
}
