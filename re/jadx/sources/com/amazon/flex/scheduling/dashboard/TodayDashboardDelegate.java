package com.amazon.flex.scheduling.dashboard;

import androidx.browser.customtabs.CustomTabsCallback;
import com.amazon.transportstops.model.GeocodeType;
import java.math.BigDecimal;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: TodayDashboardDelegate.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H&J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H&J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\rH&R\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardDelegate;", "", "snapshots", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "refresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "driverSelectedEntrance", GeocodeType.ENTRANCE, "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance;", "driverSelectedExclusiveOffer", "id", "", "instantOffersAvailability", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersAvailability;", "canChangeInstantOffersAvailability", "", "getCanChangeInstantOffersAvailability", "()Z", "setInstantOffersAvailability", CustomTabsCallback.ONLINE_EXTRAS_KEY, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshInstantOffersAvailability", "timeZone", "Ljava/time/ZoneId;", "formatBasePay", "amount", "Ljava/math/BigDecimal;", "currencyCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TodayDashboardDelegate {
    void driverSelectedEntrance(TodayDashboardEntrance entrance);

    void driverSelectedExclusiveOffer(String id);

    String formatBasePay(BigDecimal amount, String currencyCode);

    boolean getCanChangeInstantOffersAvailability();

    Flow<InstantOffersAvailability> instantOffersAvailability();

    Object refresh(Continuation<? super Unit> continuation);

    Object refreshInstantOffersAvailability(Continuation<? super InstantOffersAvailability> continuation);

    Object setInstantOffersAvailability(boolean z2, Continuation<? super InstantOffersAvailability> continuation);

    Flow<TodayDashboardSnapshot> snapshots();

    ZoneId timeZone();
}
