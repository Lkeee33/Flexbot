package com.amazon.rabbit.pickup.purf.loadingguidance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceCommand;", "", "<init>", "()V", "SwipeToFinish", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceCommand$SwipeToFinish;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingGuidanceCommand {

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceCommand$SwipeToFinish;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwipeToFinish extends LoadingGuidanceCommand {
        public static final SwipeToFinish INSTANCE = new SwipeToFinish();

        private SwipeToFinish() {
            super(null);
        }
    }

    private LoadingGuidanceCommand() {
    }

    public /* synthetic */ LoadingGuidanceCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
