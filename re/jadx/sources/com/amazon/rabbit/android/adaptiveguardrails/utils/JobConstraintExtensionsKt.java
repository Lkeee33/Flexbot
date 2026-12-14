package com.amazon.rabbit.android.adaptiveguardrails.utils;

import com.amazon.rabbit.lasthundredyards.models.JobConstraint;
import com.amazon.transportstops.model.TransportVectorInstruction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobConstraintExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"trInstructionName", "", "Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;", "getTrInstructionName", "(Lcom/amazon/rabbit/lasthundredyards/models/JobConstraint;)Ljava/lang/String;", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JobConstraintExtensionsKt {
    public static final String getTrInstructionName(JobConstraint jobConstraint) {
        Intrinsics.checkNotNullParameter(jobConstraint, "<this>");
        if (jobConstraint instanceof JobConstraint.PhotoEligible) {
            return "TAKE_PHOTO_OF_DELIVERY";
        }
        if (jobConstraint instanceof JobConstraint.VerifyAge) {
            return TransportVectorInstruction.VERIFY_AGE;
        }
        if (jobConstraint instanceof JobConstraint.RequireAttendant) {
            return TransportVectorInstruction.REQUIRE_ATTENDANT;
        }
        if (jobConstraint instanceof JobConstraint.GetSignature) {
            return "REQUIRE_SIGNATURE";
        }
        if (jobConstraint instanceof JobConstraint.CollectCash) {
            return "CASH_ON_DELIVERY";
        }
        if (jobConstraint instanceof JobConstraint.VerifyOtp) {
            return "ENHANCED_DELIVERY_VERIFICATION";
        }
        if (jobConstraint instanceof JobConstraint.NoScanRequired) {
            return "NONSCANNABLE";
        }
        if (jobConstraint instanceof JobConstraint.PartialReject) {
            return "PARTIAL_REJECT";
        }
        if (jobConstraint instanceof JobConstraint.DeliverToLocker) {
            return "DELIVER_TO_LOCKER";
        }
        if (jobConstraint instanceof JobConstraint.DeliverToStore) {
            return "DELIVER_TO_STORE";
        }
        if (jobConstraint instanceof JobConstraint.DeliverToNonAmazonLocker) {
            return "DELIVER_TO_NON_AMAZON_LOCKER";
        }
        if (jobConstraint instanceof JobConstraint.DeliverToPickupPoint) {
            return "DELIVER_TO_PICKUP_POINT";
        }
        if (jobConstraint instanceof JobConstraint.DeliverToDdu) {
            return "DELIVER_TO_DDU";
        }
        if (jobConstraint instanceof JobConstraint.SecureDelivery) {
            return TransportVectorInstruction.SECURE_DELIVERY;
        }
        if (jobConstraint instanceof JobConstraint.SecureDeliveryEligible) {
            return "SECURE_DELIVERY_ELIGIBLE";
        }
        if (jobConstraint instanceof JobConstraint.SecureDeliveryVehicle) {
            return TransportVectorInstruction.SECURE_DELIVERY_VEHICLE;
        }
        if (jobConstraint instanceof JobConstraint.OpenBoxDelivery) {
            return "OPEN_BOX_DELIVERY";
        }
        if (jobConstraint instanceof JobConstraint.BottleDeposit) {
            return "BOTTLE_DEPOSIT";
        }
        if (jobConstraint instanceof JobConstraint.ValueCommensurateEligible) {
            return "VALUE_COMMENSURATE_ELIGIBLE";
        }
        if (jobConstraint instanceof JobConstraint.RequireRecipientName) {
            return "REQUIRE_RECIPIENT_NAME";
        }
        return null;
    }
}
