package kotlin.concurrent;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Timer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TimersKt {

    /* JADX INFO: renamed from: kotlin.concurrent.TimersKt$timerTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Timer.kt */
    public static final class AnonymousClass1 extends TimerTask {
        public final /* synthetic */ Function1<TimerTask, Unit> $action;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super TimerTask, Unit> function1) {
            this.$action = function1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            this.$action.invoke(this);
        }
    }

    private static final Timer fixedRateTimer(String str, boolean z2, long j2, long j3, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.scheduleAtFixedRate(new AnonymousClass1(action), j2, j3);
        return timer;
    }

    private static final Timer fixedRateTimer(String str, boolean z2, Date startAt, long j2, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.scheduleAtFixedRate(new AnonymousClass1(action), startAt, j2);
        return timer;
    }

    public static /* synthetic */ Timer fixedRateTimer$default(String str, boolean z2, long j2, long j3, Function1 action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.scheduleAtFixedRate(new AnonymousClass1(action), j2, j3);
        return timer;
    }

    public static /* synthetic */ Timer fixedRateTimer$default(String str, boolean z2, Date startAt, long j2, Function1 action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.scheduleAtFixedRate(new AnonymousClass1(action), startAt, j2);
        return timer;
    }

    private static final TimerTask schedule(Timer timer, long j2, long j3, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.schedule(anonymousClass1, j2, j3);
        return anonymousClass1;
    }

    private static final TimerTask schedule(Timer timer, long j2, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.schedule(anonymousClass1, j2);
        return anonymousClass1;
    }

    private static final TimerTask schedule(Timer timer, Date time, long j2, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.schedule(anonymousClass1, time, j2);
        return anonymousClass1;
    }

    private static final TimerTask schedule(Timer timer, Date time, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.schedule(anonymousClass1, time);
        return anonymousClass1;
    }

    private static final TimerTask scheduleAtFixedRate(Timer timer, long j2, long j3, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.scheduleAtFixedRate(anonymousClass1, j2, j3);
        return anonymousClass1;
    }

    private static final TimerTask scheduleAtFixedRate(Timer timer, Date time, long j2, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(timer, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(action, "action");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(action);
        timer.scheduleAtFixedRate(anonymousClass1, time, j2);
        return anonymousClass1;
    }

    public static final Timer timer(String str, boolean z2) {
        return str == null ? new Timer(z2) : new Timer(str, z2);
    }

    private static final Timer timer(String str, boolean z2, long j2, long j3, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.schedule(new AnonymousClass1(action), j2, j3);
        return timer;
    }

    private static final Timer timer(String str, boolean z2, Date startAt, long j2, Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.schedule(new AnonymousClass1(action), startAt, j2);
        return timer;
    }

    public static /* synthetic */ Timer timer$default(String str, boolean z2, long j2, long j3, Function1 action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.schedule(new AnonymousClass1(action), j2, j3);
        return timer;
    }

    public static /* synthetic */ Timer timer$default(String str, boolean z2, Date startAt, long j2, Function1 action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(action, "action");
        Timer timer = timer(str, z2);
        timer.schedule(new AnonymousClass1(action), startAt, j2);
        return timer;
    }

    private static final TimerTask timerTask(Function1<? super TimerTask, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new AnonymousClass1(action);
    }
}
