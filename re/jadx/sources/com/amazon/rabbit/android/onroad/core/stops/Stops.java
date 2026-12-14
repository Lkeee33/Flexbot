package com.amazon.rabbit.android.onroad.core.stops;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopCategory;
import com.amazon.rabbit.android.data.stops.model.StopProgressStatus;
import com.amazon.rabbit.android.data.stops.model.StopType;
import com.amazon.rabbit.android.data.stops.model.Substop;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public interface Stops {
    void addReturnToStationStop();

    boolean areTrIdsAcceptedOrAssigned(@NonNull List<String> list);

    @WorkerThread
    default void changeStopProgressStatus(String str, StopProgressStatus stopProgressStatus) {
        changeStopProgressStatus(str, stopProgressStatus, true);
    }

    @WorkerThread
    void changeStopProgressStatus(String str, StopProgressStatus stopProgressStatus, boolean z2);

    @NonNull
    List<Stop> getAllStops();

    int getCompletedStops();

    Set<Stop> getCompletedStops(Collection<Substop> collection);

    @Nullable
    Stop getCurrentStop();

    int getNotCompletedStops();

    List<Stop> getPendingAndReattemptableStopsInExecutionOrder();

    List<Stop> getPendingStopsInExecutionOrder();

    void getPickUpStop(boolean z2);

    void getPickUpStopAfterDelay(int i2, boolean z2);

    int getSequenceNumberForStop(String str);

    Stop getStationPickupStop();

    @Nullable
    Stop getStopByKey(String str);

    List<Stop> getStopsByTypeAndCategory(StopCategory stopCategory, StopType stopType, boolean z2);

    List<Substop> getSubstops(List<String> list);

    List<TRandItems> getTRsAndItemsInStop(Stop stop);

    List<TRandItems> getTRsAndItemsInSubstops(List<Substop> list);

    List<TransportRequest> getTaskConvertedTrsInStop(Stop stop);

    Set<String> getTrIdsWithDivertStops();

    List<TransportRequest> getTransportRequestsInStop(Stop stop);

    List<TransportRequest> getTransportRequestsInSubstops(List<Substop> list);

    boolean isBulkPickup(Stop stop, boolean z2);

    boolean isLateForStop(Stop stop);

    boolean isLateForStop(Stop stop, boolean z2);

    @Deprecated
    boolean isStopDueOrOverdue(Stop stop, boolean z2, boolean z3, boolean z4);

    void markCurrentStopAsSkipped(String str);

    void markPreviousStopsAsSkipped(String str);

    void recordDeliveryStopTrSentinelEvent(@NonNull Stop stop);

    boolean shouldRushStop(Stop stop);

    @Deprecated
    boolean shouldRushStopLegacy(Stop stop);

    boolean shouldShowLateDeliveryNotification(Stop stop, boolean z2);

    void sortAndFilterTRsAndItemsByDeliveryStopOrder(List<TRandItems> list);

    void updateAvailableStopStatus(Stop stop, StopProgressStatus stopProgressStatus);

    void updateSkipStatus(Stop stop);
}
