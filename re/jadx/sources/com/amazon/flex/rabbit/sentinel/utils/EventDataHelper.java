package com.amazon.flex.rabbit.sentinel.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.common.SelfieInstructionData;
import com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric.SentinelValues;
import com.amazon.flex.rabbit.sentinel.statemachine.tools.SentinelSMStatusType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventDataHelper.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/utils/EventDataHelper;", "", "<init>", "()V", "getSentinelValues", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/SentinelValues;", "instructionMessage", "Lcom/amazon/flex/rabbit/sentinel/statemachine/common/SelfieInstructionData;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EventDataHelper {
    public static final int $stable = 0;

    @Inject
    public EventDataHelper() {
    }

    public final SentinelValues getSentinelValues(SelfieInstructionData instructionMessage) {
        Intrinsics.checkNotNullParameter(instructionMessage, "instructionMessage");
        return new SentinelValues(SentinelSMStatusType.InstructionStatus.INSTANCE.getInstructionStatus(instructionMessage.getStatus()), null);
    }
}
