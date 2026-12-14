package com.amazon.rabbit.android.routepause.business;

import com.amazon.lastmile.routepause.models.RoutePauseEnforcement;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcementStatus;
import com.amazon.nav.navigation.NavigationCancellationReason;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.android.routepause.models.CurrentEnforcement;
import com.amazon.rabbit.android.routepause.models.EnforcementType;
import com.amazon.rabbit.android.routepause.models.WaitStopEventType;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlockingEnforcementManager.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&JJ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000bH&J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H&J\b\u0010\u001f\u001a\u00020\tH&J\b\u0010 \u001a\u00020\tH&J\b\u0010!\u001a\u00020\tH&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0003H&J\u001a\u0010-\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u00072\u0006\u0010/\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\tH&J\u0018\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0018\u00103\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u00104\u001a\u00020\tH&J\b\u00105\u001a\u00020\u0003H&J\u0010\u00106\u001a\u0002072\u0006\u0010\u001a\u001a\u00020\u000bH&J\u0010\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020:H&J\u0012\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010=H&J\u0010\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u0003H&¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/routepause/business/BlockingEnforcementManager;", "", "canBlockTransporterExperienceOnContinueDuty", "", "canBlockTransporterExperience", "canSurfaceTimerToast", "getEnforcementData", "Lcom/amazon/rabbit/android/routepause/models/CurrentEnforcement;", "updateEnforcementTypeAndDuration", "", "enforcementId", "", "enforcementName", "hasDismissibleToast", "hasEnforcedDuration", Extras.INSTANT_OFFER_START_TIME, "", "endTime", ExtendedNewsfeedRow.PRIORITY, "", "metadata", "hasEnforcedBlockDuration", "id", "startEnforcedDuration", "recordItineraryAction", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "enforcementType", "Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "waitStopEventType", "Lcom/amazon/rabbit/android/routepause/models/WaitStopEventType;", "mitigateAndPreventEnforcements", "deleteActiveEnforcement", "hideToastNotification", "showPostBlockingAlert", "isInNavigationAction", "setIsInNavigationAction", "inNavigation", "isInLHYAction", "setIsInLHYAction", "inLHY", "isInStopExecution", "setIsInStopExecution", "inStopExecution", "handleToastDismiss", "withDelay", "broadcastLaunchOrUpdateToastIntent", "enforcement", "hasCancelledNavigation", "broadcastLaunchRoutePauseSafetyAlertBlockerAlert", "recordStartAction", "currentTime", "recordEndAction", "sendPendingRecordItineraryEndActions", "hasPendingEndAction", "getNavigationCancellationReason", "Lcom/amazon/nav/navigation/NavigationCancellationReason;", "notifyRoutePauseEventManager", "status", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcementStatus;", "handleIncomingEnforcement", "routePauseEnforcement", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnforcement;", "setFullScreenBlockerStatus", "isFullScreenActive", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BlockingEnforcementManager {
    void broadcastLaunchOrUpdateToastIntent(CurrentEnforcement enforcement, boolean hasCancelledNavigation);

    void broadcastLaunchRoutePauseSafetyAlertBlockerAlert();

    boolean canBlockTransporterExperience();

    boolean canBlockTransporterExperienceOnContinueDuty();

    boolean canSurfaceTimerToast();

    void deleteActiveEnforcement();

    CurrentEnforcement getEnforcementData();

    NavigationCancellationReason getNavigationCancellationReason(String enforcementType);

    void handleIncomingEnforcement(RoutePauseEnforcement routePauseEnforcement);

    void handleToastDismiss(boolean withDelay);

    boolean hasEnforcedBlockDuration(String id);

    boolean hasPendingEndAction();

    void hideToastNotification();

    boolean isInLHYAction();

    boolean isInNavigationAction();

    boolean isInStopExecution();

    void mitigateAndPreventEnforcements(long endTime);

    void notifyRoutePauseEventManager(RoutePauseEnforcementStatus status);

    void recordEndAction(long currentTime, EnforcementType enforcementType);

    void recordItineraryAction(long timestamp, EnforcementType enforcementType, WaitStopEventType waitStopEventType);

    void recordStartAction(long currentTime, EnforcementType enforcementType);

    void sendPendingRecordItineraryEndActions();

    void setFullScreenBlockerStatus(boolean isFullScreenActive);

    void setIsInLHYAction(boolean inLHY);

    void setIsInNavigationAction(boolean inNavigation);

    void setIsInStopExecution(boolean inStopExecution);

    void showPostBlockingAlert();

    void startEnforcedDuration(long startTime);

    void updateEnforcementTypeAndDuration(String enforcementId, String enforcementName, boolean hasDismissibleToast, boolean hasEnforcedDuration, long startTime, long endTime, int priority, String metadata);
}
