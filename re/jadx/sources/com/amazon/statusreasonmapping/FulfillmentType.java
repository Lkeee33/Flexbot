package com.amazon.statusreasonmapping;

import com.amazon.rabbit.android.onroad.core.scanpackages.ScanOverlayProvider;
import com.amazon.rabbit.android.presentation.pnv.LaunchPNVStateMachineActivity;
import com.amazon.rabbit.android.util.LegacyStopExecutionValidator;
import com.amazon.transportstops.model.TransportVectorInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FulfillmentType.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/statusreasonmapping/FulfillmentType;", "", "<init>", "(Ljava/lang/String;I)V", "LOCKER_PICKUP", "LOCKER_RETURN", "LOCKER_DELIVERY", "LOCKER_REDIRECT", "COUNTER_DELIVERY", "COUNTER_RETURN", ScanOverlayProvider.COUNTER_PICKUP_WORKFLOW_KEY, TransportVectorInstruction.SECURE_DELIVERY, "ELOCKER_PICKUP", "ELOCKER_DELIVERY", "PARTNER_LOCKER_DELIVERY", "UNATTENDED_DELIVERY", LaunchPNVStateMachineActivity.DEFAULT_WORKFLOW_TYPE, LegacyStopExecutionValidator.DELIVERY_TYPE_HUB, "CUSTOMER_PICKUP", LegacyStopExecutionValidator.DELIVERY_TYPE_ANCHOR_POINT, "VAS_ATTENDED_DELIVERY", "STATION_PICKUP", "INVENTORY_REPLENISHMENT_SERVICE", "ADOL_DROPOFF", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FulfillmentType {
    LOCKER_PICKUP,
    LOCKER_RETURN,
    LOCKER_DELIVERY,
    LOCKER_REDIRECT,
    COUNTER_DELIVERY,
    COUNTER_RETURN,
    COUNTER_PICKUP,
    SECURE_DELIVERY,
    ELOCKER_PICKUP,
    ELOCKER_DELIVERY,
    PARTNER_LOCKER_DELIVERY,
    UNATTENDED_DELIVERY,
    STANDARD_DELIVERY,
    HUB_DELIVERY,
    CUSTOMER_PICKUP,
    ANCHOR_POINT_DELIVERY,
    VAS_ATTENDED_DELIVERY,
    STATION_PICKUP,
    INVENTORY_REPLENISHMENT_SERVICE,
    ADOL_DROPOFF;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FulfillmentType> getEntries() {
        return $ENTRIES;
    }
}
