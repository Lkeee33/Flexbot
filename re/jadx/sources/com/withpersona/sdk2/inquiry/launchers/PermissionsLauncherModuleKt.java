package com.withpersona.sdk2.inquiry.launchers;

import androidx.activity.result.contract.ActivityResultContracts;

/* JADX INFO: compiled from: PermissionsLauncherModule.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PermissionsLauncherModuleKt {
    public static final ReusableActivityResultLauncher<String, Boolean> createRequestPermissionResultLauncher() {
        return ReusableActivityResultLauncherKt.createLauncherForActivityResult(new ActivityResultContracts.RequestPermission(), new PermissionsLauncherModuleKt$$ExternalSyntheticLambda0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createRequestPermissionResultLauncher$lambda$0(boolean z2) {
        new RequestPermissionResult();
        RequestPermissionResult.sendResults(z2);
    }
}
