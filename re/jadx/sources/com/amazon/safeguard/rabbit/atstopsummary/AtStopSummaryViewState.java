package com.amazon.safeguard.rabbit.atstopsummary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.safeguard.enforcement.EnforcementType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState;", "", "<init>", "()V", "LoadEnforcementCells", "Acknowledged", "Unacknowledged", "ReadAllEnforcements", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$Acknowledged;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$LoadEnforcementCells;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$ReadAllEnforcements;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$Unacknowledged;", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AtStopSummaryViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$Acknowledged;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState;", "<init>", "()V", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Acknowledged extends AtStopSummaryViewState {
        public static final int $stable = 0;
        public static final Acknowledged INSTANCE = new Acknowledged();

        private Acknowledged() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$LoadEnforcementCells;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState;", "enforcementCells", "", "Lcom/amazon/safeguard/enforcement/EnforcementType;", "<init>", "(Ljava/util/List;)V", "getEnforcementCells", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadEnforcementCells extends AtStopSummaryViewState {
        public static final int $stable = 8;
        private final List<EnforcementType> enforcementCells;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LoadEnforcementCells(List<? extends EnforcementType> enforcementCells) {
            super(null);
            Intrinsics.checkNotNullParameter(enforcementCells, "enforcementCells");
            this.enforcementCells = enforcementCells;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoadEnforcementCells copy$default(LoadEnforcementCells loadEnforcementCells, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = loadEnforcementCells.enforcementCells;
            }
            return loadEnforcementCells.copy(list);
        }

        public final List<EnforcementType> component1() {
            return this.enforcementCells;
        }

        public final LoadEnforcementCells copy(List<? extends EnforcementType> enforcementCells) {
            Intrinsics.checkNotNullParameter(enforcementCells, "enforcementCells");
            return new LoadEnforcementCells(enforcementCells);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadEnforcementCells) && Intrinsics.areEqual(this.enforcementCells, ((LoadEnforcementCells) other).enforcementCells);
        }

        public final List<EnforcementType> getEnforcementCells() {
            return this.enforcementCells;
        }

        public int hashCode() {
            return this.enforcementCells.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LoadEnforcementCells(enforcementCells=", CrashDetailKeys.CLOSED_PARENTHESIS, this.enforcementCells);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$ReadAllEnforcements;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState;", "<init>", "()V", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadAllEnforcements extends AtStopSummaryViewState {
        public static final int $stable = 0;
        public static final ReadAllEnforcements INSTANCE = new ReadAllEnforcements();

        private ReadAllEnforcements() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState$Unacknowledged;", "Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopSummaryViewState;", "<init>", "()V", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unacknowledged extends AtStopSummaryViewState {
        public static final int $stable = 0;
        public static final Unacknowledged INSTANCE = new Unacknowledged();

        private Unacknowledged() {
            super(null);
        }
    }

    private AtStopSummaryViewState() {
    }

    public /* synthetic */ AtStopSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
