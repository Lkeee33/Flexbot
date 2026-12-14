package com.amazon.rabbit.breaks.data.itinerary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreakInfo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo;", "", "<init>", "()V", "BreakInProgress", "NextPendingBreak", "NoPendingBreaks", "NoBreaksExperience", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$BreakInProgress;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NextPendingBreak;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NoBreaksExperience;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NoPendingBreaks;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BreakInfo {

    /* JADX INFO: compiled from: BreakInfo.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$BreakInProgress;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo;", "currentBreak", "Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "<init>", "(Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;)V", "getCurrentBreak", "()Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BreakInProgress extends BreakInfo {
        private final ItineraryPlannedBreak currentBreak;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BreakInProgress(ItineraryPlannedBreak currentBreak) {
            super(null);
            Intrinsics.checkNotNullParameter(currentBreak, "currentBreak");
            this.currentBreak = currentBreak;
        }

        public static /* synthetic */ BreakInProgress copy$default(BreakInProgress breakInProgress, ItineraryPlannedBreak itineraryPlannedBreak, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itineraryPlannedBreak = breakInProgress.currentBreak;
            }
            return breakInProgress.copy(itineraryPlannedBreak);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryPlannedBreak getCurrentBreak() {
            return this.currentBreak;
        }

        public final BreakInProgress copy(ItineraryPlannedBreak currentBreak) {
            Intrinsics.checkNotNullParameter(currentBreak, "currentBreak");
            return new BreakInProgress(currentBreak);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BreakInProgress) && Intrinsics.areEqual(this.currentBreak, ((BreakInProgress) other).currentBreak);
        }

        public final ItineraryPlannedBreak getCurrentBreak() {
            return this.currentBreak;
        }

        public int hashCode() {
            return this.currentBreak.hashCode();
        }

        public String toString() {
            return "BreakInProgress(currentBreak=" + this.currentBreak + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BreakInfo.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NextPendingBreak;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo;", "plannedBreak", "Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "nextPlannedReminder", "", "<init>", "(Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;J)V", "getPlannedBreak", "()Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "getNextPlannedReminder", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NextPendingBreak extends BreakInfo {
        private final long nextPlannedReminder;
        private final ItineraryPlannedBreak plannedBreak;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextPendingBreak(ItineraryPlannedBreak plannedBreak, long j2) {
            super(null);
            Intrinsics.checkNotNullParameter(plannedBreak, "plannedBreak");
            this.plannedBreak = plannedBreak;
            this.nextPlannedReminder = j2;
        }

        public static /* synthetic */ NextPendingBreak copy$default(NextPendingBreak nextPendingBreak, ItineraryPlannedBreak itineraryPlannedBreak, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itineraryPlannedBreak = nextPendingBreak.plannedBreak;
            }
            if ((i2 & 2) != 0) {
                j2 = nextPendingBreak.nextPlannedReminder;
            }
            return nextPendingBreak.copy(itineraryPlannedBreak, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryPlannedBreak getPlannedBreak() {
            return this.plannedBreak;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getNextPlannedReminder() {
            return this.nextPlannedReminder;
        }

        public final NextPendingBreak copy(ItineraryPlannedBreak plannedBreak, long nextPlannedReminder) {
            Intrinsics.checkNotNullParameter(plannedBreak, "plannedBreak");
            return new NextPendingBreak(plannedBreak, nextPlannedReminder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextPendingBreak)) {
                return false;
            }
            NextPendingBreak nextPendingBreak = (NextPendingBreak) other;
            return Intrinsics.areEqual(this.plannedBreak, nextPendingBreak.plannedBreak) && this.nextPlannedReminder == nextPendingBreak.nextPlannedReminder;
        }

        public final long getNextPlannedReminder() {
            return this.nextPlannedReminder;
        }

        public final ItineraryPlannedBreak getPlannedBreak() {
            return this.plannedBreak;
        }

        public int hashCode() {
            return Long.hashCode(this.nextPlannedReminder) + (this.plannedBreak.hashCode() * 31);
        }

        public String toString() {
            return "NextPendingBreak(plannedBreak=" + this.plannedBreak + ", nextPlannedReminder=" + this.nextPlannedReminder + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BreakInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NoBreaksExperience;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo;", "<init>", "()V", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoBreaksExperience extends BreakInfo {
        public static final NoBreaksExperience INSTANCE = new NoBreaksExperience();

        private NoBreaksExperience() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BreakInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo$NoPendingBreaks;", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakInfo;", "<init>", "()V", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoPendingBreaks extends BreakInfo {
        public static final NoPendingBreaks INSTANCE = new NoPendingBreaks();

        private NoPendingBreaks() {
            super(null);
        }
    }

    private BreakInfo() {
    }

    public /* synthetic */ BreakInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
