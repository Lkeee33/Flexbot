package com.amazon.rabbit.android.onroad.getnextfulfillmentstatemachine;

import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetNextFulfillmentStateMachineInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0016\u0010\f\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003\"\u0016\u0010\u000e\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0003\"\u0016\u0010\u0010\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003\"\u0016\u0010\u0012\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0003\"\u0016\u0010\u0014\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0003\"\u0016\u0010\u0016\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0003\"\u0016\u0010\u0018\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0019\u0010\u0003\"\u0016\u0010\u001a\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u001b\u0010\u0003\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"STANDARD_DELIVERY_STATE_MACHINE_NAME", "", "getSTANDARD_DELIVERY_STATE_MACHINE_NAME$annotations", "()V", "STANDARD_DELIVERY_STATE_MACHINE_NAME_V2", "getSTANDARD_DELIVERY_STATE_MACHINE_NAME_V2$annotations", "LOCKER_STATE_MACHINE_NAME", "getLOCKER_STATE_MACHINE_NAME$annotations", "COUNTER_STATE_MACHINE_NAME", "getCOUNTER_STATE_MACHINE_NAME$annotations", "EVERYWHERE_LOCKER_STATE_MACHINE_NAME", "getEVERYWHERE_LOCKER_STATE_MACHINE_NAME$annotations", "SECURE_DELIVERY_STATE_MACHINE_NAME", "getSECURE_DELIVERY_STATE_MACHINE_NAME$annotations", "HUB_DELIVERY_STATE_MACHINE_NAME", "getHUB_DELIVERY_STATE_MACHINE_NAME$annotations", "HUB_DELIVERY_V2_STATE_MACHINE_NAME", "getHUB_DELIVERY_V2_STATE_MACHINE_NAME$annotations", "ANCHOR_POINT_STATE_MACHINE_NAME", "getANCHOR_POINT_STATE_MACHINE_NAME$annotations", "EXCHANGE_STATE_MACHINE_NAME", "getEXCHANGE_STATE_MACHINE_NAME$annotations", "UNIFIED_PICKUPS_V2_STATE_MACHINE_NAME", "getUNIFIED_PICKUPS_V2_STATE_MACHINE_NAME$annotations", "VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME", "getVAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME$annotations", "ALTERNATE_DROPOFF_LOCATION_STATE_MACHINE", "getALTERNATE_DROPOFF_LOCATION_STATE_MACHINE$annotations", "INVENTORY_REPLENISHMENT_STATE_MACHINE_NAME", "RabbitAndroidOnRoad_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GetNextFulfillmentStateMachineInteractorKt {
    public static final String ALTERNATE_DROPOFF_LOCATION_STATE_MACHINE = "AlternateDropoffLocationStateMachine";
    public static final String ANCHOR_POINT_STATE_MACHINE_NAME = "RabbitAnchorPointWorkflowStateMachine";
    public static final String COUNTER_STATE_MACHINE_NAME = "CounterWorkflowStateMachineV5";
    public static final String EVERYWHERE_LOCKER_STATE_MACHINE_NAME = "ELockerWorkflowStateMachine";
    public static final String EXCHANGE_STATE_MACHINE_NAME = "ExchangeFlowStateMachine";
    public static final String HUB_DELIVERY_STATE_MACHINE_NAME = "RabbitHubDPWorkflowStateMachine";
    public static final String HUB_DELIVERY_V2_STATE_MACHINE_NAME = "RabbitHubDPWorkflowStateMachineV2";
    public static final String INVENTORY_REPLENISHMENT_STATE_MACHINE_NAME = "ReplenishmentServiceWorkflowSubstopSelectionStateMachine";
    public static final String LOCKER_STATE_MACHINE_NAME = "LockerWorkflowStateMachine";
    public static final String SECURE_DELIVERY_STATE_MACHINE_NAME = "SecureDeliveryFulfillmentErrorHandlerStateMachine";
    public static final String STANDARD_DELIVERY_STATE_MACHINE_NAME = "StandardDeliveryStateMachine";
    public static final String STANDARD_DELIVERY_STATE_MACHINE_NAME_V2 = "StandardDeliveryStateMachineV2";
    public static final String UNIFIED_PICKUPS_V2_STATE_MACHINE_NAME = "UnifiedPickupCustomerReturnStateMachineV2";
    public static final String VAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME = "VasAttendedDeliveryStateMachine";

    @VisibleForTesting
    public static /* synthetic */ void getALTERNATE_DROPOFF_LOCATION_STATE_MACHINE$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getANCHOR_POINT_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getCOUNTER_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getEVERYWHERE_LOCKER_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getEXCHANGE_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getHUB_DELIVERY_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getHUB_DELIVERY_V2_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLOCKER_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSECURE_DELIVERY_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSTANDARD_DELIVERY_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSTANDARD_DELIVERY_STATE_MACHINE_NAME_V2$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getUNIFIED_PICKUPS_V2_STATE_MACHINE_NAME$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getVAS_ATTENDED_DELIVERY_STATE_MACHINE_NAME$annotations() {
    }
}
