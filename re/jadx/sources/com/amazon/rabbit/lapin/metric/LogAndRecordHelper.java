package com.amazon.rabbit.lapin.metric;

import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: compiled from: LogAndRecordHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0088\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H\u0016J\u0088\u0001\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H\u0016Jv\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0016Jv\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0016J'\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/LogAndRecordHelper;", "", "metricsService", "Lcom/amazon/rabbit/lapin/metric/MetricsService;", "getMetricsService", "()Lcom/amazon/rabbit/lapin/metric/MetricsService;", "getCaughtLocation", "", "logAndRecordError", "", "message", "throwable", "", "exceptionClass", "exceptionMessage", "errorType", "errorSubtype", "errorCode", "extraAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "logAndRecordWarn", "messageLambda", "Lkotlin/Function0;", "logAndRecordTimeout", "responseTopic", "timeoutDuration", "Lkotlin/time/Duration;", "logAndRecordTimeout-SxA4cEA", "(Ljava/lang/String;Ljava/lang/String;J)V", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LogAndRecordHelper {

    /* JADX INFO: compiled from: LogAndRecordHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getCaughtLocation(LogAndRecordHelper logAndRecordHelper) {
            return LogAndRecordHelper.super.getCaughtLocation();
        }

        @Deprecated
        public static void logAndRecordError(LogAndRecordHelper logAndRecordHelper, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(message, "message");
            LogAndRecordHelper.super.logAndRecordError(message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void logAndRecordError(LogAndRecordHelper logAndRecordHelper, Throwable th, String str, String str2, String str3, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2, Function0<String> messageLambda) {
            Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
            LogAndRecordHelper.super.logAndRecordError(th, str, str2, str3, map, map2, messageLambda);
        }

        @Deprecated
        /* JADX INFO: renamed from: logAndRecordTimeout-SxA4cEA, reason: not valid java name */
        public static void m19240logAndRecordTimeoutSxA4cEA(LogAndRecordHelper logAndRecordHelper, String message, String responseTopic, long j2) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
            LogAndRecordHelper.super.mo15929logAndRecordTimeoutSxA4cEA(message, responseTopic, j2);
        }

        @Deprecated
        public static void logAndRecordWarn(LogAndRecordHelper logAndRecordHelper, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(message, "message");
            LogAndRecordHelper.super.logAndRecordWarn(message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void logAndRecordWarn(LogAndRecordHelper logAndRecordHelper, Throwable th, String str, String str2, String str3, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2, Function0<String> messageLambda) {
            Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
            LogAndRecordHelper.super.logAndRecordWarn(th, str, str2, str3, map, map2, messageLambda);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordError$default(LogAndRecordHelper logAndRecordHelper, String str, Throwable th, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordError");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) != 0) {
            str6 = null;
        }
        if ((i2 & 128) != 0) {
            map = null;
        }
        if ((i2 & 256) != 0) {
            map2 = null;
        }
        logAndRecordHelper.logAndRecordError(str, th, str2, str3, str4, str5, str6, map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordError$default(LogAndRecordHelper logAndRecordHelper, Throwable th, String str, String str2, String str3, Map map, Map map2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordError");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            map = null;
        }
        if ((i2 & 32) != 0) {
            map2 = null;
        }
        logAndRecordHelper.logAndRecordError(th, str, str2, str3, map, map2, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordWarn$default(LogAndRecordHelper logAndRecordHelper, String str, Throwable th, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordWarn");
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) != 0) {
            str6 = null;
        }
        if ((i2 & 128) != 0) {
            map = null;
        }
        if ((i2 & 256) != 0) {
            map2 = null;
        }
        logAndRecordHelper.logAndRecordWarn(str, th, str2, str3, str4, str5, str6, map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordWarn$default(LogAndRecordHelper logAndRecordHelper, Throwable th, String str, String str2, String str3, Map map, Map map2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordWarn");
        }
        if ((i2 & 1) != 0) {
            th = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            map = null;
        }
        if ((i2 & 32) != 0) {
            map2 = null;
        }
        logAndRecordHelper.logAndRecordWarn(th, str, str2, str3, map, map2, function0);
    }

    default String getCaughtLocation() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    MetricsService getMetricsService();

    default void logAndRecordError(String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
        Intrinsics.checkNotNullParameter(message, "message");
        getMetricsService().logAndRecordError(getCaughtLocation(), message, throwable, exceptionClass, exceptionMessage, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics);
    }

    default void logAndRecordError(Throwable throwable, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics, Function0<String> messageLambda) {
        Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
        logAndRecordError$default(this, messageLambda.invoke(), throwable, null, null, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics, 12, null);
    }

    /* JADX INFO: renamed from: logAndRecordTimeout-SxA4cEA */
    default void mo15929logAndRecordTimeoutSxA4cEA(String message, String responseTopic, long timeoutDuration) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
        logAndRecordError$default(this, message, null, null, null, "TIMEOUT", responseTopic, null, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(EventMetrics.DURATION, Double.valueOf(Duration.m22791getInWholeSecondsimpl(timeoutDuration)))), 206, null);
    }

    default void logAndRecordWarn(String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
        Intrinsics.checkNotNullParameter(message, "message");
        getMetricsService().logAndRecordWarn(getCaughtLocation(), message, throwable, exceptionClass, exceptionMessage, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics);
    }

    default void logAndRecordWarn(Throwable throwable, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics, Function0<String> messageLambda) {
        Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
        logAndRecordWarn$default(this, messageLambda.invoke(), throwable, null, null, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics, 12, null);
    }
}
