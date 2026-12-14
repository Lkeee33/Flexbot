package com.amazon.rabbit.android.tedp;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.tedp.permissions.PermissionManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommunicationLayerManager.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\u00020\u000b*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/tedp/CommunicationLayerManager;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "permissionManager", "Lcom/amazon/rabbit/android/tedp/permissions/PermissionManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/tedp/permissions/PermissionManager;)V", "tryStart", "", "isCommunicationLayerEnabled", "", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)Z", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommunicationLayerManager {
    public static final int $stable = 8;
    private final PermissionManager permissionManager;
    private final WeblabManager weblabManager;

    @Inject
    public CommunicationLayerManager(WeblabManager weblabManager, PermissionManager permissionManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        this.weblabManager = weblabManager;
        this.permissionManager = permissionManager;
    }

    private final boolean isCommunicationLayerEnabled(WeblabManager weblabManager) {
        return weblabManager.isTreatment(Weblab.TEDP_COMMUNICATIONS_INTEGRATION, "T1");
    }

    public final void tryStart() {
        if (isCommunicationLayerEnabled(this.weblabManager)) {
            RLog.i("CommunicationLayerManager", "Starting communication layer", (Throwable) null);
            this.permissionManager.updatePermissions(true);
        }
    }
}
