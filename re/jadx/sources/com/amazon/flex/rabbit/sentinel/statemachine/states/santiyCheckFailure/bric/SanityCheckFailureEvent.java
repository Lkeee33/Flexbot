package com.amazon.flex.rabbit.sentinel.statemachine.states.santiyCheckFailure.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SanityCheckFailureInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureEvent;", "", "<init>", "()V", "RetakeTapped", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureEvent$RetakeTapped;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SanityCheckFailureEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SanityCheckFailureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureEvent$RetakeTapped;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/santiyCheckFailure/bric/SanityCheckFailureEvent;", "<init>", "()V", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetakeTapped extends SanityCheckFailureEvent {
        public static final int $stable = 0;
        public static final RetakeTapped INSTANCE = new RetakeTapped();

        private RetakeTapped() {
            super(null);
        }
    }

    private SanityCheckFailureEvent() {
    }

    public /* synthetic */ SanityCheckFailureEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
