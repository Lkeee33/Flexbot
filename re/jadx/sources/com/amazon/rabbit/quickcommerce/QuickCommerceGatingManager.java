package com.amazon.rabbit.quickcommerce;

import com.amazon.rabbit.tsms.Session;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: QuickCommerceGatingManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\fH&J\u0014\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/quickcommerce/QuickCommerceGatingManager;", "", "isQCShortReservationEnabled", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "Lcom/amazon/rabbit/tsms/Session;", "isQCShortReservationEnabledWithCachedSession", "isQuickCommerceGatingEnabled", "isReservationDisplayModificationsEnabled", "isReservationDisplayModificationsForDAEnabled", "getPickupDeliveryCalloutType", "Lcom/amazon/rabbit/quickcommerce/PickupDeliveryCalloutType;", "isUnifiedOrchestratorEnabled", "isUnifiedOrchestratorEnabledWithConfig", "configIsUnified", "isQCForceItineraryRefreshEnabled", "isQCPrioritySyncForPickupUnblocked", "excludesPickupMagicStop", "excludesMagicStopInPickupActivity", "hidesWorkedReservationCards", "usesNonBlockingStateMachineTermination", "suppressesDaseOffDutyRenderWhileSessionActive", "fixesPickupCompletionThreadingAnr", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QuickCommerceGatingManager {

    /* JADX INFO: compiled from: QuickCommerceGatingManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isUnifiedOrchestratorEnabled$default(QuickCommerceGatingManager quickCommerceGatingManager, Session session, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isUnifiedOrchestratorEnabled");
        }
        if ((i2 & 1) != 0) {
            session = null;
        }
        return quickCommerceGatingManager.isUnifiedOrchestratorEnabled(session);
    }

    boolean excludesMagicStopInPickupActivity();

    boolean excludesPickupMagicStop();

    boolean fixesPickupCompletionThreadingAnr();

    PickupDeliveryCalloutType getPickupDeliveryCalloutType();

    boolean hidesWorkedReservationCards();

    boolean isQCForceItineraryRefreshEnabled();

    boolean isQCPrioritySyncForPickupUnblocked();

    Object isQCShortReservationEnabled(Continuation<? super Boolean> continuation);

    boolean isQCShortReservationEnabled(Session session);

    boolean isQCShortReservationEnabledWithCachedSession();

    boolean isQuickCommerceGatingEnabled();

    boolean isReservationDisplayModificationsEnabled();

    boolean isReservationDisplayModificationsForDAEnabled();

    boolean isUnifiedOrchestratorEnabled(Session session);

    boolean isUnifiedOrchestratorEnabledWithConfig(Session session, boolean configIsUnified);

    boolean suppressesDaseOffDutyRenderWhileSessionActive();

    boolean usesNonBlockingStateMachineTermination();
}
