package com.amazon.flex.rabbit.sentinel.verification;

import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import com.amazon.rabbit.instruction.client.kotlin.InstructionTypeData;
import com.amazon.rabbit.instruction.client.kotlin.TakeSelfie;
import kotlin.Metadata;

/* JADX INFO: compiled from: VerificationStatusResolver.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"isEligibleForVerificationStatus", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "RabbitSentinelAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VerificationStatusResolverKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isEligibleForVerificationStatus(Instruction instruction) {
        InstructionTypeData typeData = instruction.getTypeData();
        TakeSelfie takeSelfie = typeData instanceof TakeSelfie ? (TakeSelfie) typeData : null;
        return (takeSelfie == null || instruction.getStatus() == Instruction.Status.COMPLETED || instruction.getStatus() == Instruction.Status.REJECTED || takeSelfie.getBiometricChallengeType() != TakeSelfie.BiometricChallengeType.LIVENESS) ? false : true;
    }
}
