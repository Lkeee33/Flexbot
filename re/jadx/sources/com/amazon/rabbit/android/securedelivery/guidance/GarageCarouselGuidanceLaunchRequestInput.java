package com.amazon.rabbit.android.securedelivery.guidance;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetSecureDeliveryGarageCarouselGuidanceLaunchRequestTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/guidance/GarageCarouselGuidanceLaunchRequestInput;", "", "workflowType", "Lcom/amazon/rabbit/android/securedelivery/guidance/GarageGuidanceWorkflowType;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/guidance/GarageGuidanceWorkflowType;)V", "getWorkflowType", "()Lcom/amazon/rabbit/android/securedelivery/guidance/GarageGuidanceWorkflowType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GarageCarouselGuidanceLaunchRequestInput {
    private final GarageGuidanceWorkflowType workflowType;

    /* JADX WARN: Multi-variable type inference failed */
    public GarageCarouselGuidanceLaunchRequestInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GarageCarouselGuidanceLaunchRequestInput(GarageGuidanceWorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.workflowType = workflowType;
    }

    public /* synthetic */ GarageCarouselGuidanceLaunchRequestInput(GarageGuidanceWorkflowType garageGuidanceWorkflowType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? GarageGuidanceWorkflowType.SECURE_DELIVERY : garageGuidanceWorkflowType);
    }

    public static /* synthetic */ GarageCarouselGuidanceLaunchRequestInput copy$default(GarageCarouselGuidanceLaunchRequestInput garageCarouselGuidanceLaunchRequestInput, GarageGuidanceWorkflowType garageGuidanceWorkflowType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            garageGuidanceWorkflowType = garageCarouselGuidanceLaunchRequestInput.workflowType;
        }
        return garageCarouselGuidanceLaunchRequestInput.copy(garageGuidanceWorkflowType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GarageGuidanceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public final GarageCarouselGuidanceLaunchRequestInput copy(GarageGuidanceWorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new GarageCarouselGuidanceLaunchRequestInput(workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GarageCarouselGuidanceLaunchRequestInput) && this.workflowType == ((GarageCarouselGuidanceLaunchRequestInput) other).workflowType;
    }

    public final GarageGuidanceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode();
    }

    public String toString() {
        return "GarageCarouselGuidanceLaunchRequestInput(workflowType=" + this.workflowType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
