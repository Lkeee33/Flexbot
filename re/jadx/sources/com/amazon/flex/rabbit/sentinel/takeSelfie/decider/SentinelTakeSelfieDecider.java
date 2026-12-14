package com.amazon.flex.rabbit.sentinel.takeSelfie.decider;

import com.amazon.flex.rabbit.sentinel.takeSelfie.decider.data.SentinelTakeSelfieDeciderData;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import kotlin.Metadata;

/* JADX INFO: compiled from: SentinelTakeSelfieDecider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/SentinelTakeSelfieDecider;", "", "shouldTakeSelfie", "", "selfieInstruction", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "sentinelTakeSelfieDeciderData", "Lcom/amazon/flex/rabbit/sentinel/takeSelfie/decider/data/SentinelTakeSelfieDeciderData;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SentinelTakeSelfieDecider {
    boolean shouldTakeSelfie(Instruction selfieInstruction, SentinelTakeSelfieDeciderData sentinelTakeSelfieDeciderData);
}
