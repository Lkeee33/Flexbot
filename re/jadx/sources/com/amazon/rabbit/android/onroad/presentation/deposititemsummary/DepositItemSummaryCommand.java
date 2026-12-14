package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DepositItemSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand;", "", "<init>", "()V", "LaunchCallSupport", "Complete", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand$LaunchCallSupport;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DepositItemSummaryCommand {

    /* JADX INFO: compiled from: DepositItemSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends DepositItemSummaryCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DepositItemSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand$LaunchCallSupport;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/DepositItemSummaryCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchCallSupport extends DepositItemSummaryCommand {
        public static final LaunchCallSupport INSTANCE = new LaunchCallSupport();

        private LaunchCallSupport() {
            super(null);
        }
    }

    private DepositItemSummaryCommand() {
    }

    public /* synthetic */ DepositItemSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
