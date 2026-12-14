package com.amazon.rabbit.android.presentation.dastandings;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DAStandingsStateManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dastandings/DAStandingsStateManager;", "", "remoteConfig", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "state", "Lcom/amazon/rabbit/android/presentation/dastandings/DAStandingsStateManager$Status;", "isDAStandingsEnabled", "", "updateStatus", "", "Status", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class DAStandingsStateManager {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfig;
    private Status state;

    /* JADX INFO: compiled from: DAStandingsStateManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dastandings/DAStandingsStateManager$Status;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        ENABLED,
        DISABLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public DAStandingsStateManager(RemoteConfigFacade remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.remoteConfig = remoteConfig;
    }

    public final synchronized boolean isDAStandingsEnabled() {
        Status status;
        Status status2;
        try {
            if (this.state == null) {
                updateStatus();
            }
            status = Status.ENABLED;
            status2 = this.state;
            if (status2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("state");
                status2 = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return status == status2;
    }

    public final synchronized void updateStatus() {
        try {
            if (this.remoteConfig.isFeatureEnabled(RemoteFeature.DA_STANDINGS)) {
                this.state = Status.ENABLED;
            } else {
                this.state = Status.DISABLED;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
