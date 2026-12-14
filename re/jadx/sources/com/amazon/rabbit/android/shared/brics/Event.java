package com.amazon.rabbit.android.shared.brics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ParentInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Event;", "", "<init>", "()V", "ExecutionStarted", "ExecutionCompleted", "Lcom/amazon/rabbit/android/shared/brics/Event$ExecutionCompleted;", "Lcom/amazon/rabbit/android/shared/brics/Event$ExecutionStarted;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Event {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ParentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Event$ExecutionCompleted;", "Lcom/amazon/rabbit/android/shared/brics/Event;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExecutionCompleted extends Event {
        public static final int $stable = 0;
        public static final ExecutionCompleted INSTANCE = new ExecutionCompleted();

        private ExecutionCompleted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ParentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Event$ExecutionStarted;", "Lcom/amazon/rabbit/android/shared/brics/Event;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ExecutionStarted extends Event {
        public static final int $stable = 0;
        public static final ExecutionStarted INSTANCE = new ExecutionStarted();

        private ExecutionStarted() {
            super(null);
        }
    }

    private Event() {
    }

    public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
