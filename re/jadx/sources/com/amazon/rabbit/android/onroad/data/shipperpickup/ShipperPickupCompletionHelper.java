package com.amazon.rabbit.android.onroad.data.shipperpickup;

import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShipperPickupCompletionHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JO\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u000eJC\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/shipperpickup/ShipperPickupCompletionHelper;", "", "completePickupWithPickedUpPackages", "", "pickedUpTrIds", "", "", "exceptionTrIdsToReasonCodesMap", "", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "taskConvertedTrIds", "stopId", "isScanlessWorkflow", "", "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Integer;", "completePickupWithStopLevelException", "unpickupableTrIds", "stopExceptionReason", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Z)Ljava/lang/Integer;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ShipperPickupCompletionHelper {
    Integer completePickupWithPickedUpPackages(List<String> pickedUpTrIds, Map<String, ? extends TransportObjectReason> exceptionTrIdsToReasonCodesMap, List<String> taskConvertedTrIds, String stopId, boolean isScanlessWorkflow);

    Integer completePickupWithStopLevelException(String stopId, List<String> taskConvertedTrIds, List<String> unpickupableTrIds, TransportObjectReason stopExceptionReason, boolean isScanlessWorkflow);
}
