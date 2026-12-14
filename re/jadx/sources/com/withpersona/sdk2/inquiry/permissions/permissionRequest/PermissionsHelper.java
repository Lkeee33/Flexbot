package com.withpersona.sdk2.inquiry.permissions.permissionRequest;

import android.os.Bundle;
import androidx.core.os.BundleCompat;
import androidx.fragment.app.FragmentManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/permissions/permissionRequest/PermissionsHelper;", "", "<init>", "()V", "Companion", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PermissionsHelper {
    public static final String REQUEST_KEY = "pi2_permission_request_request";
    public static final String RESULT_KEY = "pi2_result";
    public FragmentManager fragmentManager;
    public Integer viewId;

    @Inject
    public PermissionsHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerResultListener$lambda$0(String requestKey, Bundle result) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(result, "result");
        PermissionRequestFragment.PermissionRequestFragmentResult permissionRequestFragmentResult = (PermissionRequestFragment.PermissionRequestFragmentResult) BundleCompat.getParcelable(result, RESULT_KEY, PermissionRequestFragment.PermissionRequestFragmentResult.class);
        if (permissionRequestFragmentResult != null) {
            new PermissionRequestLauncherResult();
            PermissionRequestLauncherResult.sendResult(permissionRequestFragmentResult);
        }
    }
}
