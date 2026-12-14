package com.google.firebase.iid.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
/* JADX INFO: loaded from: classes14.dex */
public interface FirebaseInstanceIdInternal {
    void addNewTokenListener();

    @Nullable
    String getToken();

    @NonNull
    Task<String> getTokenTask();
}
