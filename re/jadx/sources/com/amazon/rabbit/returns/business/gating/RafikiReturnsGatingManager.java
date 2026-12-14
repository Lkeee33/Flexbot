package com.amazon.rabbit.returns.business.gating;

import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.returns.business.returnsreminderservice.RTSGetRemindersResponse;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.statemachine.ReturnsStateMachineLaunchSource;
import kotlin.Metadata;

/* JADX INFO: compiled from: RafikiReturnsGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u0007H&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0007H&J\b\u0010\u0010\u001a\u00020\u0007H&J\b\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0007H&J\b\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0007H&J\b\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0017\u001a\u00020\u0007H&J\b\u0010\u0018\u001a\u00020\u0007H&J\b\u0010\u0019\u001a\u00020\u0007H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/gating/RafikiReturnsGatingManager;", "", "getReturnsVersion", "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getRrsReminderTimeoutMillis", "", "isGetRemindersRequestResponseEnabled", "", "launchSource", "Lcom/amazon/rabbit/returns/framework/statemachine/ReturnsStateMachineLaunchSource;", NotificationCompat.CATEGORY_REMINDER, "Lcom/amazon/rabbit/returns/business/returnsreminderservice/RTSGetRemindersResponse$Reminders;", "isHomescreenCardsEnabled", "shouldSendBeaconEvents", "createsFilteredMagicStop", "isReturnsStateMachineEnabled", "isCReturnsUpdateReasonCodeGatingEnabled", "isEndWorkReturnFlowEnabled", "enablesEndWorkThroughGating", "isDeltaVEnabled", "enablesItineraryReRouteThroughGating", "isReducedRrsCallsEnabled", "isANRFixEnabled", "usesCachedSessionEnhancements", "isForcedAssociateDebriefEnabled", "isSowSessionReconciliationFixEnabled", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RafikiReturnsGatingManager {
    boolean createsFilteredMagicStop();

    boolean enablesEndWorkThroughGating();

    boolean enablesItineraryReRouteThroughGating();

    ReturnsVersion getReturnsVersion();

    ReturnsVersion getReturnsVersion(ReturnsStateMachineLaunchSource launchSource, RTSGetRemindersResponse.Reminders reminder);

    long getRrsReminderTimeoutMillis();

    boolean isANRFixEnabled();

    boolean isCReturnsUpdateReasonCodeGatingEnabled();

    boolean isDeltaVEnabled();

    boolean isEndWorkReturnFlowEnabled();

    boolean isForcedAssociateDebriefEnabled();

    boolean isGetRemindersRequestResponseEnabled();

    boolean isHomescreenCardsEnabled();

    boolean isReducedRrsCallsEnabled();

    boolean isReturnsStateMachineEnabled();

    boolean isSowSessionReconciliationFixEnabled();

    boolean shouldSendBeaconEvents();

    boolean usesCachedSessionEnhancements();
}
