package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes14.dex */
public final class GetIdListener implements StateListener {
    public final TaskCompletionSource<String> taskCompletionSource;

    public GetIdListener(TaskCompletionSource<String> taskCompletionSource) {
        this.taskCompletionSource = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.StateListener
    public final boolean onException(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    public final boolean onStateReached(PersistedInstallationEntry persistedInstallationEntry) {
        if (persistedInstallationEntry.getRegistrationStatus() != PersistedInstallation.RegistrationStatus.UNREGISTERED && persistedInstallationEntry.getRegistrationStatus() != PersistedInstallation.RegistrationStatus.REGISTERED && persistedInstallationEntry.getRegistrationStatus() != PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
            return false;
        }
        this.taskCompletionSource.trySetResult(persistedInstallationEntry.getFirebaseInstallationId());
        return true;
    }
}
