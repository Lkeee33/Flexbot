package com.amazon.flex.rabbit.sentinel.takeSelfie.decider;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data.RabbitWorkflowName;
import com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data.SentinelTakeSelfieDeciderData;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultSentinelTakeSelfieDecider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/DefaultSentinelTakeSelfieDecider;", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/SentinelTakeSelfieDecider;", "<init>", "()V", "shouldTakeSelfie", "", "selfieInstruction", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "sentinelTakeSelfieDeciderData", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/SentinelTakeSelfieDeciderData;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultSentinelTakeSelfieDecider implements SentinelTakeSelfieDecider {
    public static final int $stable = 0;

    @Inject
    public DefaultSentinelTakeSelfieDecider() {
    }

    @Override // com.amazon.flex.rabbit.sentinel.takeSelfie.decider.SentinelTakeSelfieDecider
    public boolean shouldTakeSelfie(Instruction selfieInstruction, SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData) {
        Intrinsics.checkNotNullParameter(sentinelTakeSelfieDeciderData, "sentinelTakeSelfieDeciderData");
        return selfieInstruction != null && RabbitWorkflowName.CHECK_IN == sentinelTakeSelfieDeciderData.getRabbitWorkflowName();
    }
}
