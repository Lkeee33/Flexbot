package com.google.firebase.installations;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.zzw;

/* JADX INFO: loaded from: classes14.dex */
public interface FirebaseInstallationsApi {
    @NonNull
    Task<String> getId();

    @NonNull
    zzw getToken();
}
