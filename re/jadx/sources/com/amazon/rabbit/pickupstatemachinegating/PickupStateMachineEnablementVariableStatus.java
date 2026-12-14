package com.amazon.rabbit.pickupstatemachinegating;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupStateMachineEnablementVariableStatus.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/pickupstatemachinegating/PickupStateMachineEnablementVariableStatus;", "", "enabled", "", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "Lcom/amazon/rabbit/pickupstatemachinegating/PickupGatingWeblabTreatment;", "<init>", "(ZLcom/amazon/rabbit/pickupstatemachinegating/PickupGatingWeblabTreatment;)V", "getEnabled", "()Z", "getTreatment", "()Lcom/amazon/rabbit/pickupstatemachinegating/PickupGatingWeblabTreatment;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupStateMachineEnablementVariableStatus {
    private final boolean enabled;
    private final PickupGatingWeblabTreatment treatment;

    public PickupStateMachineEnablementVariableStatus(boolean z2, PickupGatingWeblabTreatment treatment) {
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        this.enabled = z2;
        this.treatment = treatment;
    }

    public /* synthetic */ PickupStateMachineEnablementVariableStatus(boolean z2, PickupGatingWeblabTreatment pickupGatingWeblabTreatment, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? PickupGatingWeblabTreatment.C : pickupGatingWeblabTreatment);
    }

    public static /* synthetic */ PickupStateMachineEnablementVariableStatus copy$default(PickupStateMachineEnablementVariableStatus pickupStateMachineEnablementVariableStatus, boolean z2, PickupGatingWeblabTreatment pickupGatingWeblabTreatment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = pickupStateMachineEnablementVariableStatus.enabled;
        }
        if ((i2 & 2) != 0) {
            pickupGatingWeblabTreatment = pickupStateMachineEnablementVariableStatus.treatment;
        }
        return pickupStateMachineEnablementVariableStatus.copy(z2, pickupGatingWeblabTreatment);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PickupGatingWeblabTreatment getTreatment() {
        return this.treatment;
    }

    public final PickupStateMachineEnablementVariableStatus copy(boolean enabled, PickupGatingWeblabTreatment treatment) {
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        return new PickupStateMachineEnablementVariableStatus(enabled, treatment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupStateMachineEnablementVariableStatus)) {
            return false;
        }
        PickupStateMachineEnablementVariableStatus pickupStateMachineEnablementVariableStatus = (PickupStateMachineEnablementVariableStatus) other;
        return this.enabled == pickupStateMachineEnablementVariableStatus.enabled && this.treatment == pickupStateMachineEnablementVariableStatus.treatment;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final PickupGatingWeblabTreatment getTreatment() {
        return this.treatment;
    }

    public int hashCode() {
        return this.treatment.hashCode() + (Boolean.hashCode(this.enabled) * 31);
    }

    public String toString() {
        return "PickupStateMachineEnablementVariableStatus(enabled=" + this.enabled + ", treatment=" + this.treatment + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
