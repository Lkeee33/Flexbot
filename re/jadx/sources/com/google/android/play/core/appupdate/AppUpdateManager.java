package com.google.android.play.core.appupdate;

import android.content.IntentSender;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public interface AppUpdateManager {
    @NonNull
    Task<AppUpdateInfo> getAppUpdateInfo();

    boolean startUpdateFlowForResult(@NonNull AppUpdateInfo appUpdateInfo, @NonNull FragmentActivity fragmentActivity, @NonNull AppUpdateOptions appUpdateOptions, int i2) throws IntentSender.SendIntentException;
}
