package com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InstructionLoaderInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderEvent;", "", "<init>", "()V", "UiDisplayed", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderEvent$UiDisplayed;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InstructionLoaderEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: InstructionLoaderInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderEvent$UiDisplayed;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/InstructionLoaderEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiDisplayed extends InstructionLoaderEvent {
        public static final int $stable = 0;
        public static final UiDisplayed INSTANCE = new UiDisplayed();

        private UiDisplayed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UiDisplayed);
        }

        public int hashCode() {
            return -893839443;
        }

        public String toString() {
            return "UiDisplayed";
        }
    }

    private InstructionLoaderEvent() {
    }

    public /* synthetic */ InstructionLoaderEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
