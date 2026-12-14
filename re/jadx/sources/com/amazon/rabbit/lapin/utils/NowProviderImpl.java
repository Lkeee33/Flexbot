package com.amazon.rabbit.lapin.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import java.time.Clock;
import java.time.Instant;
import java.time.ZonedDateTime;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001b\u0010\u0002\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/lapin/utils/NowProviderImpl;", "Lcom/amazon/rabbit/lapin/utils/NowProvider;", "clock", "Lkotlin/Function0;", "Ljava/time/Clock;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getClock", "()Ljava/time/Clock;", "clock$delegate", "Lkotlin/Lazy;", "now", "Ljava/time/ZonedDateTime;", "nowInstant", "Ljava/time/Instant;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NowProviderImpl implements NowProvider {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: clock$delegate, reason: from kotlin metadata */
    private final Lazy clock;

    public NowProviderImpl(Function0<? extends Clock> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = LazyKt.lazy(clock);
    }

    private final Clock getClock() {
        return (Clock) this.clock.getValue();
    }

    @Override // com.amazon.rabbit.lapin.utils.NowProvider
    public ZonedDateTime now() {
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(getClock());
        Intrinsics.checkNotNullExpressionValue(zonedDateTimeNow, "now(...)");
        return zonedDateTimeNow;
    }

    @Override // com.amazon.rabbit.lapin.utils.NowProvider
    public /* bridge */ long nowInEpochMilli() {
        return super.nowInEpochMilli();
    }

    @Override // com.amazon.rabbit.lapin.utils.NowProvider
    public Instant nowInstant() {
        Instant instantNow = Instant.now(getClock());
        Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
        return instantNow;
    }

    @Override // com.amazon.rabbit.lapin.utils.NowProvider
    public /* bridge */ String nowIsoString() {
        return super.nowIsoString();
    }
}
