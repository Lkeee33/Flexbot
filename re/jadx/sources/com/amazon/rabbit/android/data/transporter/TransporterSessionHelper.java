package com.amazon.rabbit.android.data.transporter;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.manager.SessionRepository;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopCategory;
import com.amazon.rabbit.android.data.sync.DataSyncFailedException;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.stops.Stops;
import com.amazon.rabbit.nfcscan.NFCScanGatingManager;
import com.amazon.rabbit.tsms.ExternalSessionConfigurationEnum;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterSessionHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001eB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/transporter/TransporterSessionHelper;", "", "transporterAttributeStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "sessionRepository", "Lcom/amazon/rabbit/android/data/manager/SessionRepository;", MagicStopsDaoConstants.TABLE_STOPS, "Lcom/amazon/rabbit/android/onroad/core/stops/Stops;", "scanGatingManager", "Lcom/amazon/rabbit/nfcscan/NFCScanGatingManager;", "<init>", "(Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;Lcom/amazon/rabbit/android/data/manager/SessionRepository;Lcom/amazon/rabbit/android/onroad/core/stops/Stops;Lcom/amazon/rabbit/nfcscan/NFCScanGatingManager;)V", "getTransporterAttributeStore", "()Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "getSessionRepository", "()Lcom/amazon/rabbit/android/data/manager/SessionRepository;", "getStops", "()Lcom/amazon/rabbit/android/onroad/core/stops/Stops;", "getScanGatingManager", "()Lcom/amazon/rabbit/nfcscan/NFCScanGatingManager;", "shouldBlockManualPickup", "", "isIdVerificationRequired", "isNFCScanRequired", "isLinkedCheckinRequired", "canExecuteIdVerification", "shouldExecuteIdVerification", "shouldExecuteNFCScan", "getCheckInSyncState", "Lcom/amazon/rabbit/android/data/transporter/TransporterSessionHelper$WorkflowState;", "WorkflowState", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public class TransporterSessionHelper {
    public static final int $stable = 8;
    private final NFCScanGatingManager scanGatingManager;
    private final SessionRepository sessionRepository;
    private final Stops stops;
    private final TransporterAttributeStore transporterAttributeStore;

    /* JADX INFO: compiled from: TransporterSessionHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/transporter/TransporterSessionHelper$WorkflowState;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "STATE_SYNC_ISSUE", "NETWORK_FAILURE", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum WorkflowState {
        SUCCESS,
        STATE_SYNC_ISSUE,
        NETWORK_FAILURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<WorkflowState> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public TransporterSessionHelper(TransporterAttributeStore transporterAttributeStore, SessionRepository sessionRepository, Stops stops, NFCScanGatingManager scanGatingManager) {
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(scanGatingManager, "scanGatingManager");
        this.transporterAttributeStore = transporterAttributeStore;
        this.sessionRepository = sessionRepository;
        this.stops = stops;
        this.scanGatingManager = scanGatingManager;
    }

    private final boolean canExecuteIdVerification() {
        Stop currentStop = this.stops.getCurrentStop();
        return currentStop == null || StopCategory.PICKUP_START_WORK == currentStop.getStopCategory();
    }

    public WorkflowState getCheckInSyncState() throws DataSyncFailedException {
        try {
            this.sessionRepository.forceSyncTransporterSession();
            return WorkflowState.SUCCESS;
        } catch (NetworkFailureException e2) {
            RLog.i("TransporterSessionHelper", "Tried to sync session but failed: " + e2, (Throwable) null);
            return WorkflowState.NETWORK_FAILURE;
        }
    }

    public final NFCScanGatingManager getScanGatingManager() {
        return this.scanGatingManager;
    }

    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    public final Stops getStops() {
        return this.stops;
    }

    public final TransporterAttributeStore getTransporterAttributeStore() {
        return this.transporterAttributeStore;
    }

    public boolean isIdVerificationRequired() {
        Map<ExternalSessionConfigurationEnum, Boolean> sessionConfiguration = this.transporterAttributeStore.getSessionConfiguration();
        if (sessionConfiguration == null) {
            RLog.w("TransporterSessionHelper", "Session configuration is null, is the transporter on duty? : " + this.transporterAttributeStore.isTransporterOnDuty(), (Throwable) null);
            return false;
        }
        ExternalSessionConfigurationEnum externalSessionConfigurationEnum = ExternalSessionConfigurationEnum.REQUIRE_ID_VERIFICATION;
        RLog.i("TransporterSessionHelper", "REQUIRE_ID_VERIFICATION session config is set to: " + sessionConfiguration.get(externalSessionConfigurationEnum), (Throwable) null);
        Boolean bool = sessionConfiguration.get(externalSessionConfigurationEnum);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isLinkedCheckinRequired() {
        Map<ExternalSessionConfigurationEnum, Boolean> sessionConfiguration = this.transporterAttributeStore.getSessionConfiguration();
        if (sessionConfiguration == null) {
            RLog.w("TransporterSessionHelper", "Session configuration is null, is the transporter on duty? : " + this.transporterAttributeStore.isTransporterOnDuty(), (Throwable) null);
            return false;
        }
        ExternalSessionConfigurationEnum externalSessionConfigurationEnum = ExternalSessionConfigurationEnum.REQUIRE_LINKED_CHECKIN;
        RLog.i("TransporterSessionHelper", "REQUIRE_LINKED_CHECKIN session config is set to: " + sessionConfiguration.get(externalSessionConfigurationEnum), (Throwable) null);
        Boolean bool = sessionConfiguration.get(externalSessionConfigurationEnum);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isNFCScanRequired() {
        Map<ExternalSessionConfigurationEnum, Boolean> sessionConfiguration = this.transporterAttributeStore.getSessionConfiguration();
        if (sessionConfiguration == null) {
            RLog.w("TransporterSessionHelper", "Session configuration is null, is the transporter on duty? : " + this.transporterAttributeStore.isTransporterOnDuty(), (Throwable) null);
            return false;
        }
        ExternalSessionConfigurationEnum externalSessionConfigurationEnum = ExternalSessionConfigurationEnum.REQUIRE_NFC_SCAN;
        RLog.i("TransporterSessionHelper", "REQUIRE_NFC_SCAN session config is set to: " + sessionConfiguration.get(externalSessionConfigurationEnum), (Throwable) null);
        Boolean bool = sessionConfiguration.get(externalSessionConfigurationEnum);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean shouldBlockManualPickup() {
        Map<ExternalSessionConfigurationEnum, Boolean> sessionConfiguration = this.transporterAttributeStore.getSessionConfiguration();
        if (sessionConfiguration == null) {
            RLog.w("TransporterSessionHelper", "Session configuration is null, is the transporter on duty? : " + this.transporterAttributeStore.isTransporterOnDuty(), (Throwable) null);
            return false;
        }
        ExternalSessionConfigurationEnum externalSessionConfigurationEnum = ExternalSessionConfigurationEnum.BLOCK_MANUAL_PICKUP;
        RLog.i("TransporterSessionHelper", "BLOCK_MANUAL_PICKUP session config is set to: " + sessionConfiguration.get(externalSessionConfigurationEnum), (Throwable) null);
        Boolean bool = sessionConfiguration.get(externalSessionConfigurationEnum);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean shouldExecuteIdVerification() {
        return isIdVerificationRequired() && canExecuteIdVerification();
    }

    public boolean shouldExecuteNFCScan() {
        return this.scanGatingManager.isNFCScanEnabled() && isNFCScanRequired();
    }
}
