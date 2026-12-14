package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellSelectionHolder.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellSelectionHolder;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "shell", "Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellAssembler;", "getShell", "()Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellAssembler;", "setShell", "(Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellAssembler;)V", "todaySource", "Lcom/amazon/flex/scheduling/offers/offerexperience/TodayDashboardSnapshotSource;", "getTodaySource", "()Lcom/amazon/flex/scheduling/offers/offerexperience/TodayDashboardSnapshotSource;", "setTodaySource", "(Lcom/amazon/flex/scheduling/offers/offerexperience/TodayDashboardSnapshotSource;)V", "release", "", "assembler", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingShellSelectionHolder extends ViewModel {
    public static final int $stable = 8;
    private volatile SchedulingShellAssembler shell;
    private TodayDashboardSnapshotSource todaySource;

    public final SchedulingShellAssembler getShell() {
        return this.shell;
    }

    public final TodayDashboardSnapshotSource getTodaySource() {
        return this.todaySource;
    }

    public final void release(SchedulingShellAssembler assembler) {
        Intrinsics.checkNotNullParameter(assembler, "assembler");
        if (this.shell == assembler) {
            this.shell = null;
        }
    }

    public final void setShell(SchedulingShellAssembler schedulingShellAssembler) {
        this.shell = schedulingShellAssembler;
    }

    public final void setTodaySource(TodayDashboardSnapshotSource todayDashboardSnapshotSource) {
        this.todaySource = todayDashboardSnapshotSource;
    }
}
