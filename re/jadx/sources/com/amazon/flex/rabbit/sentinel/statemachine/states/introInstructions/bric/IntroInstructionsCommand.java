package com.amazon.flex.rabbit.sentinel.statemachine.states.introInstructions.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IntroInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/introInstructions/bric/IntroInstructionsCommand;", "", "<init>", "()V", "Begin", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/introInstructions/bric/IntroInstructionsCommand$Begin;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IntroInstructionsCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: IntroInstructionsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/introInstructions/bric/IntroInstructionsCommand$Begin;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/introInstructions/bric/IntroInstructionsCommand;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Begin extends IntroInstructionsCommand {
        public static final int $stable = 0;
        public static final Begin INSTANCE = new Begin();

        private Begin() {
            super(null);
        }
    }

    private IntroInstructionsCommand() {
    }

    public /* synthetic */ IntroInstructionsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
