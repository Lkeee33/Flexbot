package com.amazon.rabbit.android.presentation.itinerary.injection;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.data.stops.model.Stop;
import k.Y$$ExternalSyntheticLambda20;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteInjectionStopsExtensions.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/injection/RouteInjectionDebugOverride;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "predicate", "Lkotlin/Function1;", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getPredicate", "()Lkotlin/jvm/functions/Function1;", "setPredicate", "(Lkotlin/jvm/functions/Function1;)V", "isInjectedStop", "stop", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@VisibleForTesting
public final class RouteInjectionDebugOverride {
    private static volatile boolean enabled;
    public static final RouteInjectionDebugOverride INSTANCE = new RouteInjectionDebugOverride();
    private static volatile Function1<? super Stop, Boolean> predicate = new Y$$ExternalSyntheticLambda20(7);

    private RouteInjectionDebugOverride() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean predicate$lambda$0(Stop it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final Function1<Stop, Boolean> getPredicate() {
        return predicate;
    }

    public final boolean isInjectedStop(Stop stop) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        return enabled && predicate.invoke(stop).booleanValue();
    }

    public final void setEnabled(boolean z2) {
        enabled = z2;
    }

    public final void setPredicate(Function1<? super Stop, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        predicate = function1;
    }
}
