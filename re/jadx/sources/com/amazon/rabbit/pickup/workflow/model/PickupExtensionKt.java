package com.amazon.rabbit.pickup.workflow.model;

import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupExtension.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;", "getStateMachineName", "(Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;)Ljava/lang/String;", "RabbitPickup-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PickupExtensionKt {

    /* JADX INFO: compiled from: PickupExtension.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickupExtensionType.values().length];
            try {
                iArr[PickupExtensionType.BEACONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupExtensionType.WAIT_FOR_DISPATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupExtensionType.PICKUP_SUMMARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickupExtensionType.CART_SCAN_PICKUP_LOADING_GUIDANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PickupExtensionType.PICKUP_COMPLETE_ITINERARY_UPDATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getStateMachineName(PickupExtensionType pickupExtensionType) {
        Intrinsics.checkNotNullParameter(pickupExtensionType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[pickupExtensionType.ordinal()];
        if (i2 == 1) {
            return "BluetoothBeaconsExtensionStateMachine";
        }
        if (i2 == 2) {
            return "WaitForDispatchExtensionStateMachine";
        }
        if (i2 == 3) {
            return "PickupSummaryExtensionStateMachine";
        }
        if (i2 == 4) {
            return "CartScanPickupLoadingGuidanceExtensionStateMachine";
        }
        if (i2 == 5) {
            return "PickupCompleteItineraryUpdateExtensionStateMachine";
        }
        throw new NoWhenBranchMatchedException();
    }
}
