package com.amazon.flex.scheduling.instantoffers.reach;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: ReachClock.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u000f\u0010\u0002\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/ReachClock;", "", "now", "Lkotlin/time/Duration;", "now-UwyO8pc", "()J", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReachClock {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ReachClock.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/ReachClock$Companion;", "", "<init>", "()V", "ElapsedRealtime", "Lcom/amazon/flex/scheduling/instantoffers/reach/ReachClock;", "getElapsedRealtime", "()Lcom/amazon/flex/scheduling/instantoffers/reach/ReachClock;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ReachClock ElapsedRealtime = new ReachClock() { // from class: com.amazon.flex.scheduling.instantoffers.reach.ReachClock$Companion$ElapsedRealtime$1
            @Override // com.amazon.flex.scheduling.instantoffers.reach.ReachClock
            /* JADX INFO: renamed from: now-UwyO8pc */
            public long mo11827nowUwyO8pc() {
                Duration.Companion companion = Duration.Companion;
                return DurationKt.toDuration(SystemClock.elapsedRealtimeNanos(), DurationUnit.NANOSECONDS);
            }
        };

        private Companion() {
        }

        public final ReachClock getElapsedRealtime() {
            return ElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: now-UwyO8pc, reason: not valid java name */
    long mo11827nowUwyO8pc();
}
