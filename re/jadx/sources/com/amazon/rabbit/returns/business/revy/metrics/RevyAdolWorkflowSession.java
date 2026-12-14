package com.amazon.rabbit.returns.business.revy.metrics;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import v.i$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: RevyAdolWorkflowSession.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 22\u00020\u0001:\u000212B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\u001bJ\b\u0010\u001f\u001a\u00020\u001bH\u0002J\u0006\u0010 \u001a\u00020\rJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\rJ\u0006\u0010$\u001a\u00020\rJ\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u001bJ\u0006\u0010'\u001a\u00020\u001bJ\u0015\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020*¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u001bJ\r\u0010-\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010.J\u0006\u0010/\u001a\u00020\u001bJ\u0006\u00100\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolWorkflowSession;", "", "<init>", "()V", "lock", "nanoTimeSource", "Lkotlin/Function0;", "", "getNanoTimeSource$RabbitReturns_Kotlin_release", "()Lkotlin/jvm/functions/Function0;", "setNanoTimeSource$RabbitReturns_Kotlin_release", "(Lkotlin/jvm/functions/Function0;)V", "revyWorkflowId", "", "routeId", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "entryPoint", "Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$EntryPoint;", "tsmsSessionId", "listLoadedNanos", "Ljava/lang/Long;", "selectCtaNanos", "syncStartNanos", "selectionSuccessNanos", "refreshCount", "", "start", "", "setTsmsSessionId", "setEntryPoint", "end", "resetPassScopedProgress", "revyWorkflowIdOrUnknown", "routeIdOrAbsent", "entryPointOrUnknown", "returnsVersionOrUnknown", "tsmsSessionIdOrEmpty", "markListLoaded", "markSelectCta", "markSyncStart", "elapsedMs", "marker", "Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolWorkflowSession$TimingMarker;", "(Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolWorkflowSession$TimingMarker;)Ljava/lang/Long;", "markSelectionSuccess", "consumeSelectionSuccess", "()Ljava/lang/Long;", "resetRefreshCount", "incrementAndGetRefreshCount", "TimingMarker", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RevyAdolWorkflowSession {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long NANOS_PER_MILLI = 1000000;
    private RevyAdolMetricsKeys.EntryPoint entryPoint;
    private Long listLoadedNanos;
    private final Object lock = new Object();
    private Function0<Long> nanoTimeSource = new i$$ExternalSyntheticLambda2(8);
    private int refreshCount;
    private String returnsVersion;
    private String revyWorkflowId;
    private String routeId;
    private Long selectCtaNanos;
    private Long selectionSuccessNanos;
    private Long syncStartNanos;
    private String tsmsSessionId;

    /* JADX INFO: compiled from: RevyAdolWorkflowSession.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolWorkflowSession$Companion;", "", "<init>", "()V", "NANOS_PER_MILLI", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RevyAdolWorkflowSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolWorkflowSession$TimingMarker;", "", "<init>", "(Ljava/lang/String;I)V", "LIST_LOADED", "SELECT_CTA", "SYNC_START", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TimingMarker {
        LIST_LOADED,
        SELECT_CTA,
        SYNC_START;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<TimingMarker> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RevyAdolWorkflowSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimingMarker.values().length];
            try {
                iArr[TimingMarker.LIST_LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimingMarker.SELECT_CTA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimingMarker.SYNC_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RevyAdolWorkflowSession() {
    }

    private final void resetPassScopedProgress() {
        this.listLoadedNanos = null;
        this.selectCtaNanos = null;
        this.syncStartNanos = null;
        this.selectionSuccessNanos = null;
        this.refreshCount = 0;
    }

    public static /* synthetic */ void start$default(RevyAdolWorkflowSession revyAdolWorkflowSession, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        revyAdolWorkflowSession.start(str, str2, str3);
    }

    public final Long consumeSelectionSuccess() {
        synchronized (this.lock) {
            Long l2 = this.selectionSuccessNanos;
            if (l2 == null) {
                return null;
            }
            long jLongValue = l2.longValue();
            this.selectionSuccessNanos = null;
            return Long.valueOf(RangesKt___RangesKt.coerceAtLeast((this.nanoTimeSource.invoke().longValue() - jLongValue) / 1000000, 0L));
        }
    }

    public final Long elapsedMs(TimingMarker marker) {
        Long l2;
        Intrinsics.checkNotNullParameter(marker, "marker");
        synchronized (this.lock) {
            try {
                int i2 = WhenMappings.$EnumSwitchMapping$0[marker.ordinal()];
                if (i2 == 1) {
                    l2 = this.listLoadedNanos;
                } else if (i2 == 2) {
                    l2 = this.selectCtaNanos;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    l2 = this.syncStartNanos;
                }
                if (l2 == null) {
                    return null;
                }
                return Long.valueOf(RangesKt___RangesKt.coerceAtLeast((this.nanoTimeSource.invoke().longValue() - l2.longValue()) / 1000000, 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void end() {
        synchronized (this.lock) {
            this.revyWorkflowId = null;
            this.routeId = null;
            this.returnsVersion = null;
            this.tsmsSessionId = null;
            this.entryPoint = null;
            resetPassScopedProgress();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String entryPointOrUnknown() {
        RevyAdolMetricsKeys.EntryPoint entryPoint;
        String value;
        synchronized (this.lock) {
            entryPoint = this.entryPoint;
        }
        return (entryPoint == null || (value = entryPoint.getValue()) == null) ? RevyAdolMetricsKeys.EntryPoint.UNKNOWN.getValue() : value;
    }

    public final Function0<Long> getNanoTimeSource$RabbitReturns_Kotlin_release() {
        return this.nanoTimeSource;
    }

    public final int incrementAndGetRefreshCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.refreshCount + 1;
            this.refreshCount = i2;
        }
        return i2;
    }

    public final void markListLoaded() {
        synchronized (this.lock) {
            this.listLoadedNanos = this.nanoTimeSource.invoke();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void markSelectCta() {
        synchronized (this.lock) {
            this.selectCtaNanos = this.nanoTimeSource.invoke();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void markSelectionSuccess() {
        synchronized (this.lock) {
            this.selectionSuccessNanos = this.nanoTimeSource.invoke();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void markSyncStart() {
        synchronized (this.lock) {
            this.syncStartNanos = this.nanoTimeSource.invoke();
            this.refreshCount = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void resetRefreshCount() {
        synchronized (this.lock) {
            this.refreshCount = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String returnsVersionOrUnknown() {
        String str;
        synchronized (this.lock) {
            str = this.returnsVersion;
        }
        return str == null ? "UNKNOWN" : str;
    }

    public final String revyWorkflowIdOrUnknown() {
        String str;
        synchronized (this.lock) {
            str = this.revyWorkflowId;
        }
        return str == null ? RevyAdolMetricsKeys.UNKNOWN_REVY_WORKFLOW : str;
    }

    public final String routeIdOrAbsent() {
        String str;
        synchronized (this.lock) {
            str = this.routeId;
        }
        return str == null ? "UNKNOWN" : str;
    }

    public final void setEntryPoint(RevyAdolMetricsKeys.EntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        synchronized (this.lock) {
            this.entryPoint = entryPoint;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setNanoTimeSource$RabbitReturns_Kotlin_release(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.nanoTimeSource = function0;
    }

    public final void setTsmsSessionId(String tsmsSessionId) {
        synchronized (this.lock) {
            this.tsmsSessionId = tsmsSessionId;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void start(String routeId, String returnsVersion, String tsmsSessionId) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        synchronized (this.lock) {
            this.revyWorkflowId = UUID.randomUUID().toString();
            this.routeId = routeId;
            this.returnsVersion = returnsVersion;
            this.tsmsSessionId = tsmsSessionId;
            this.entryPoint = null;
            resetPassScopedProgress();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String tsmsSessionIdOrEmpty() {
        String str;
        synchronized (this.lock) {
            str = this.tsmsSessionId;
        }
        if (str == null) {
            return "";
        }
        if (StringsKt__StringsKt.isBlank(str)) {
            str = null;
        }
        return str == null ? "" : str;
    }
}
