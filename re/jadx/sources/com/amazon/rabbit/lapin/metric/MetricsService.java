package com.amazon.rabbit.lapin.metric;

import android.os.Build;
import com.amazon.client.metrics.thirdparty.BaseMetricsServiceFactory;
import com.amazon.rabbit.android.RabbitANRHandler;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$$ExternalSyntheticLambda7;
import kotlin.streams.jdk8.StreamsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: MetricsService.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 .2\u00020\u0001:\u0001.J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0090\u0001\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010#H\u0016J\u0090\u0001\u0010(\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010#H\u0016J\u001c\u0010)\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0016J\u008c\u0001\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00072\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010#H\u0002R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/MetricsService;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "workflowType", "", "getWorkflowType", "()Ljava/lang/String;", "excludedSignatures", "", "getExcludedSignatures", "()Ljava/util/List;", "record", "", "lapinMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "event", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "recordInvalidDataError", "errorMessage", "recordInvalidTranslation", "resourceKey", "logAndRecordError", "caughtLocation", "message", "throwable", "", "exceptionClass", "exceptionMessage", "errorType", "errorSubtype", "errorCode", "extraAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "logAndRecordWarn", "findCallerSignature", "additionalExcludes", "logAndRecord", "severity", "Lcom/amazon/rabbit/lapin/metric/ErrorMetricSeverity;", "Companion", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricsService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MetricsService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/MetricsService$Companion;", "", "<init>", "()V", "DEFAULT_EXCLUDED_SIGNATURES", "", "", "getDEFAULT_EXCLUDED_SIGNATURES", "()Ljava/util/List;", "findCallerSignature", "excludedSignatures", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final List<String> DEFAULT_EXCLUDED_SIGNATURES = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"StringService", BaseMetricsServiceFactory.PROGRAM_NAME_METRICS_SERVICE, "RabbitMetric", "ParameterizedString", "LapinMetric", "LogAndRecordHelper"});

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String findCallerSignature$lambda$0(List list, Stream stream) {
            Object obj;
            Intrinsics.checkNotNull(stream);
            Iterator it = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(StreamsKt.asSequence(stream), new MetricsService$Companion$$ExternalSyntheticLambda0()), new MetricsService$Companion$$ExternalSyntheticLambda1()).iterator();
            loop0: while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it2.next(), false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                obj = next;
                break;
            }
            return (String) obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean findCallerSignature$lambda$0$0(StackWalker.StackFrame stackFrame) {
            String className = stackFrame.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            return StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) RabbitANRHandler.PACKAGE_PREFIX, false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String findCallerSignature$lambda$0$1(StackWalker.StackFrame stackFrame) {
            String className = stackFrame.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            return ((String) CollectionsKt___CollectionsKt.lastOrNull(StringsKt__StringsKt.split$default((CharSequence) className, new String[]{InstructionFileId.DOT}, false, 0, 6, (Object) null))) + "::" + stackFrame.getMethodName() + ":" + stackFrame.getLineNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String findCallerSignature$lambda$1(Function1 function1, Object obj) {
            return (String) function1.invoke(obj);
        }

        public final String findCallerSignature(List<String> excludedSignatures) {
            Intrinsics.checkNotNullParameter(excludedSignatures, "excludedSignatures");
            if (Build.VERSION.SDK_INT < 34) {
                return null;
            }
            StackWalker stackWalker = StackWalker.getInstance();
            final SequencesKt___SequencesKt$$ExternalSyntheticLambda7 sequencesKt___SequencesKt$$ExternalSyntheticLambda7 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda7(excludedSignatures, 7);
            return (String) stackWalker.walk(new Function() { // from class: com.amazon.rabbit.lapin.metric.MetricsService$Companion$$ExternalSyntheticLambda3
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return MetricsService.Companion.findCallerSignature$lambda$1(sequencesKt___SequencesKt$$ExternalSyntheticLambda7, obj);
                }
            });
        }

        public final List<String> getDEFAULT_EXCLUDED_SIGNATURES() {
            return DEFAULT_EXCLUDED_SIGNATURES;
        }
    }

    /* JADX INFO: compiled from: MetricsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String findCallerSignature(MetricsService metricsService, List<String> list) {
            return MetricsService.super.findCallerSignature(list);
        }

        @Deprecated
        public static List<String> getExcludedSignatures(MetricsService metricsService) {
            return MetricsService.super.getExcludedSignatures();
        }

        @Deprecated
        public static void logAndRecordError(MetricsService metricsService, String caughtLocation, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(caughtLocation, "caughtLocation");
            Intrinsics.checkNotNullParameter(message, "message");
            MetricsService.super.logAndRecordError(caughtLocation, message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void logAndRecordWarn(MetricsService metricsService, String caughtLocation, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(caughtLocation, "caughtLocation");
            Intrinsics.checkNotNullParameter(message, "message");
            MetricsService.super.logAndRecordWarn(caughtLocation, message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void record(MetricsService metricsService, IRabbitEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            MetricsService.super.record(event);
        }

        @Deprecated
        public static void record(MetricsService metricsService, LapinMetric lapinMetric) {
            Intrinsics.checkNotNullParameter(lapinMetric, "lapinMetric");
            MetricsService.super.record(lapinMetric);
        }

        @Deprecated
        public static void recordInvalidDataError(MetricsService metricsService, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            MetricsService.super.recordInvalidDataError(errorMessage);
        }

        @Deprecated
        public static void recordInvalidTranslation(MetricsService metricsService, String resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            MetricsService.super.recordInvalidTranslation(resourceKey);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String findCallerSignature$default(MetricsService metricsService, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findCallerSignature");
        }
        if ((i2 & 1) != 0) {
            list = null;
        }
        return metricsService.findCallerSignature(list);
    }

    private default void logAndRecord(ErrorMetricSeverity severity, String caughtLocation, String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
        (severity == ErrorMetricSeverity.ERROR ? MetricsService$logAndRecord$logFunction$1.INSTANCE : MetricsService$logAndRecord$logFunction$2.INSTANCE).invoke(caughtLocation, message, throwable);
        record(LapinMetric.INSTANCE.createErrorMetric(severity.name(), caughtLocation, StringsKt___StringsKt.take(message, 200), throwable, exceptionClass, exceptionMessage, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics));
    }

    static /* synthetic */ void logAndRecord$default(MetricsService metricsService, ErrorMetricSeverity errorMetricSeverity, String str, String str2, Throwable th, String str3, String str4, String str5, String str6, String str7, Map map, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecord");
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            str4 = null;
        }
        metricsService.logAndRecord(errorMetricSeverity, str, str2, th, str3, str4, str5, str6, str7, map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordError$default(MetricsService metricsService, String str, String str2, Throwable th, String str3, String str4, String str5, String str6, String str7, Map map, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordError");
        }
        if ((i2 & 4) != 0) {
            th = null;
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
            str7 = null;
        }
        if ((i2 & 256) != 0) {
            map = null;
        }
        if ((i2 & 512) != 0) {
            map2 = null;
        }
        metricsService.logAndRecordError(str, str2, th, str3, str4, str5, str6, str7, map, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logAndRecordWarn$default(MetricsService metricsService, String str, String str2, Throwable th, String str3, String str4, String str5, String str6, String str7, Map map, Map map2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAndRecordWarn");
        }
        if ((i2 & 4) != 0) {
            th = null;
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
            str7 = null;
        }
        if ((i2 & 256) != 0) {
            map = null;
        }
        if ((i2 & 512) != 0) {
            map2 = null;
        }
        metricsService.logAndRecordWarn(str, str2, th, str3, str4, str5, str6, str7, map, map2);
    }

    default String findCallerSignature(List<String> additionalExcludes) {
        Companion companion = INSTANCE;
        List<String> excludedSignatures = getExcludedSignatures();
        if (additionalExcludes == null) {
            additionalExcludes = CollectionsKt__CollectionsKt.emptyList();
        }
        return companion.findCallerSignature(CollectionsKt___CollectionsKt.plus((Collection) excludedSignatures, (Iterable) additionalExcludes));
    }

    default List<String> getExcludedSignatures() {
        return INSTANCE.getDEFAULT_EXCLUDED_SIGNATURES();
    }

    MobileAnalyticsHelper getMobileAnalyticsHelper();

    String getWorkflowType();

    default void logAndRecordError(String caughtLocation, String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
        Intrinsics.checkNotNullParameter(caughtLocation, "caughtLocation");
        Intrinsics.checkNotNullParameter(message, "message");
        logAndRecord(ErrorMetricSeverity.ERROR, caughtLocation, message, throwable, exceptionClass, exceptionMessage, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics);
    }

    default void logAndRecordWarn(String caughtLocation, String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
        Intrinsics.checkNotNullParameter(caughtLocation, "caughtLocation");
        Intrinsics.checkNotNullParameter(message, "message");
        logAndRecord(ErrorMetricSeverity.WARNING, caughtLocation, message, throwable, exceptionClass, exceptionMessage, errorType, errorSubtype, errorCode, extraAttributes, eventMetrics);
    }

    default void record(IRabbitEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.addAttribute(EventAttributes.WORKFLOW_TYPE, getWorkflowType());
        getMobileAnalyticsHelper().record(event);
    }

    default void record(LapinMetric lapinMetric) {
        Intrinsics.checkNotNullParameter(lapinMetric, "lapinMetric");
        record(lapinMetric.getMetric());
    }

    default void recordInvalidDataError(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        record(LapinMetric.INSTANCE.createInvalidDataMetric(errorMessage, findCallerSignature$default(this, null, 1, null)));
    }

    default void recordInvalidTranslation(String resourceKey) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        record(LapinMetric.INSTANCE.createInvalidTranslationMetric(resourceKey, findCallerSignature$default(this, null, 1, null)));
    }
}
