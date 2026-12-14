package com.amazon.flex.scheduling.ui.viewutils;

import android.os.Handler;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 +2\u00020\u0001:\u0002+,B1\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\rR\"\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u0012R$\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0015R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;", "", "Lkotlin/Function1;", "Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "", "action", "", "rateLimit", "Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper$RateLimitMode;", ConfigurationConstants.AttrKeys.mode, "<init>", "(Lkotlin/jvm/functions/Function1;JLcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper$RateLimitMode;)V", "throttleActivate", "()V", "oneTimeActivate", "timerActivate", "delay", "runDelayed", "(J)V", "uiMetric", "activate", "(Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;)V", "clean", "resetTimer", "Lkotlin/jvm/functions/Function1;", "J", "getRateLimit", "()J", "Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper$RateLimitMode;", "lastClick", "getLastClick", "setLastClick", "lastMetric", "Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "getLastMetric", "()Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "setLastMetric", "Landroid/os/Handler;", "refreshHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "refreshRunnable", "Ljava/lang/Runnable;", "Companion", "RateLimitMode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RateLimitUnitWrapper {
    public static final long DEFAULT_RATE_LIMIT = 400;
    private final Function1<UIMetric, Unit> action;
    private long lastClick;
    private UIMetric lastMetric;
    private final RateLimitMode mode;
    private final long rateLimit;
    private final Handler refreshHandler;
    private Runnable refreshRunnable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static String TAG = RateLimitUnitWrapper.class.getName();

    /* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper$Companion;", "", "<init>", "()V", "DEFAULT_RATE_LIMIT", "", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "hasElapseTimePassed", "", "lastClick", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "rate", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return RateLimitUnitWrapper.TAG;
        }

        @VisibleForTesting
        public final boolean hasElapseTimePassed(long lastClick, long time, long rate) {
            if (lastClick > time) {
                Log.e(getTAG(), "Time error with click handler");
                return true;
            }
            if (lastClick + rate <= time) {
                return true;
            }
            Log.i(getTAG(), "Button click skipped due to rate limitations.");
            return false;
        }

        public final void setTAG(String str) {
            RateLimitUnitWrapper.TAG = str;
        }
    }

    /* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper$RateLimitMode;", "", "activateImpl", "Lkotlin/reflect/KFunction1;", "Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;", "", "<init>", "(Ljava/lang/String;ILkotlin/reflect/KFunction;)V", "getActivateImpl$FlexScheduling_Kotlin_release", "()Lkotlin/reflect/KFunction;", "TIMER", "THROTTLE", "ONETIME", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RateLimitMode {
        TIMER(AnonymousClass1.INSTANCE),
        THROTTLE(AnonymousClass2.INSTANCE),
        ONETIME(AnonymousClass3.INSTANCE);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final KFunction<Unit> activateImpl;

        /* JADX INFO: renamed from: com.amazon.flex.scheduling.ui.viewutils.RateLimitUnitWrapper$RateLimitMode$1, reason: invalid class name */
        /* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<RateLimitUnitWrapper, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, RateLimitUnitWrapper.class, "timerActivate", "timerActivate()V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RateLimitUnitWrapper rateLimitUnitWrapper) {
                invoke2(rateLimitUnitWrapper);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RateLimitUnitWrapper p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                p0.timerActivate();
            }
        }

        /* JADX INFO: renamed from: com.amazon.flex.scheduling.ui.viewutils.RateLimitUnitWrapper$RateLimitMode$2, reason: invalid class name */
        /* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<RateLimitUnitWrapper, Unit> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            public AnonymousClass2() {
                super(1, RateLimitUnitWrapper.class, "throttleActivate", "throttleActivate()V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RateLimitUnitWrapper rateLimitUnitWrapper) {
                invoke2(rateLimitUnitWrapper);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RateLimitUnitWrapper p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                p0.throttleActivate();
            }
        }

        /* JADX INFO: renamed from: com.amazon.flex.scheduling.ui.viewutils.RateLimitUnitWrapper$RateLimitMode$3, reason: invalid class name */
        /* JADX INFO: compiled from: RateLimitUnitWrapper.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<RateLimitUnitWrapper, Unit> {
            public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

            public AnonymousClass3() {
                super(1, RateLimitUnitWrapper.class, "oneTimeActivate", "oneTimeActivate()V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RateLimitUnitWrapper rateLimitUnitWrapper) {
                invoke2(rateLimitUnitWrapper);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RateLimitUnitWrapper p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                p0.oneTimeActivate();
            }
        }

        RateLimitMode(KFunction kFunction) {
            this.activateImpl = kFunction;
        }

        public static EnumEntries<RateLimitMode> getEntries() {
            return $ENTRIES;
        }

        public final KFunction<Unit> getActivateImpl$FlexScheduling_Kotlin_release() {
            return this.activateImpl;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RateLimitUnitWrapper(Function1<? super UIMetric, Unit> action, long j2, RateLimitMode mode) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.action = action;
        this.rateLimit = j2;
        this.mode = mode;
        this.refreshHandler = new Handler();
    }

    public /* synthetic */ RateLimitUnitWrapper(Function1 function1, long j2, RateLimitMode rateLimitMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i2 & 2) != 0 ? 400L : j2, (i2 & 4) != 0 ? RateLimitMode.THROTTLE : rateLimitMode);
    }

    public static /* synthetic */ void activate$default(RateLimitUnitWrapper rateLimitUnitWrapper, UIMetric uIMetric, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: activate");
        }
        if ((i2 & 1) != 0) {
            uIMetric = null;
        }
        rateLimitUnitWrapper.activate(uIMetric);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oneTimeActivate() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.lastClick < 1) {
            this.action.invoke(this.lastMetric);
            this.lastMetric = null;
            this.lastClick = jCurrentTimeMillis;
        }
    }

    private final synchronized void runDelayed(long delay) {
        RateLimitUnitWrapper$$ExternalSyntheticLambda0 rateLimitUnitWrapper$$ExternalSyntheticLambda0 = new RateLimitUnitWrapper$$ExternalSyntheticLambda0(this, 0);
        this.refreshHandler.postDelayed(rateLimitUnitWrapper$$ExternalSyntheticLambda0, delay);
        this.refreshRunnable = rateLimitUnitWrapper$$ExternalSyntheticLambda0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runDelayed$lambda$0(RateLimitUnitWrapper rateLimitUnitWrapper) {
        try {
            rateLimitUnitWrapper.clean();
            RLog.i("RateLimitUnitWrapper", TAG + ": Rate limit has expired; calling action!", (Throwable) null);
            rateLimitUnitWrapper.action.invoke(rateLimitUnitWrapper.lastMetric);
            rateLimitUnitWrapper.lastMetric = null;
        } catch (Exception e2) {
            RLog.e("RateLimitUnitWrapper", TAG + ": Timer callback returned but something went wrong cleaning up timer or calling the action.", e2);
        }
        rateLimitUnitWrapper.refreshRunnable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void throttleActivate() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (INSTANCE.hasElapseTimePassed(this.lastClick, jCurrentTimeMillis, this.rateLimit)) {
            this.action.invoke(this.lastMetric);
            this.lastMetric = null;
            this.lastClick = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void timerActivate() {
        long j2 = this.rateLimit;
        if (j2 == 0) {
            this.action.invoke(this.lastMetric);
            this.lastMetric = null;
        } else {
            if (this.refreshRunnable != null) {
                return;
            }
            runDelayed(j2);
        }
    }

    public final void activate(UIMetric uiMetric) {
        this.lastMetric = uiMetric;
        ((Function1) this.mode.getActivateImpl$FlexScheduling_Kotlin_release()).invoke(this);
    }

    public final void clean() {
        Runnable runnable = this.refreshRunnable;
        if (runnable != null) {
            this.refreshHandler.removeCallbacks(runnable);
        }
        this.refreshRunnable = null;
    }

    public final long getLastClick() {
        return this.lastClick;
    }

    public final UIMetric getLastMetric() {
        return this.lastMetric;
    }

    public final long getRateLimit() {
        return this.rateLimit;
    }

    public final void resetTimer() {
        this.lastClick = 0L;
    }

    public final void setLastClick(long j2) {
        this.lastClick = j2;
    }

    public final void setLastMetric(UIMetric uIMetric) {
        this.lastMetric = uIMetric;
    }
}
