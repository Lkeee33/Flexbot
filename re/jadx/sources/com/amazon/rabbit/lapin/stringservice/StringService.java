package com.amazon.rabbit.lapin.stringservice;

import com.amazon.eva.core.config.secsv2.model.Keys;
import com.amazon.rabbit.lapin.metric.CallerLogAndRecordHelper;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: StringService.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&J-\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0013\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u0014J,\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0019H&J5\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00112\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0013\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH&J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH&J3\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010 J$\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0012\b\u0002\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0019H\u0016J3\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u00112\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010#J$\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00112\u0012\b\u0002\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0019H\u0016R\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/StringService;", "Lcom/amazon/rabbit/lapin/stringservice/StringServiceBase;", "Lcom/amazon/rabbit/lapin/metric/CallerLogAndRecordHelper;", "locale", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "setLocale", "(Ljava/util/Locale;)V", "", "languageTag", "", "setData", "data", "Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "getString", "key", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "params", "", "(Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;[Ljava/lang/String;)Ljava/lang/String;", "getPlural", Keys.NUM, "", "pluralStringKey", "", "(JLcom/amazon/rabbit/lapin/stringservice/StringKeyV2;[Ljava/lang/String;)Ljava/lang/String;", "hasResource", "", "resourceKey", "hasPluralResource", "getTranslation", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "stringKey", "parameters", "(Ljava/lang/Long;Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;Ljava/util/List;)Ljava/lang/String;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StringService extends StringServiceBase, CallerLogAndRecordHelper {

    /* JADX INFO: compiled from: StringService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String checkResultAndReplace(StringService stringService, String resourceKey, List<String> list, String str) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.checkResultAndReplace(resourceKey, list, str);
        }

        @Deprecated
        public static String getCaughtLocation(StringService stringService) {
            return StringService.super.getCaughtLocation();
        }

        @Deprecated
        public static String getPlural(StringService stringService, long j2, StringKeyV2 pluralStringKey, String... params) {
            Intrinsics.checkNotNullParameter(pluralStringKey, "pluralStringKey");
            Intrinsics.checkNotNullParameter(params, "params");
            return StringService.super.getPlural(j2, pluralStringKey, params);
        }

        @Deprecated
        public static String getString(StringService stringService, StringKeyV2 key, String... params) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(params, "params");
            return StringService.super.getString(key, params);
        }

        @Deprecated
        public static String getString(StringService stringService, String resourceKey, List<String> list) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.getString(resourceKey, list);
        }

        @Deprecated
        public static String getString(StringService stringService, String resourceKey, String... params) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            Intrinsics.checkNotNullParameter(params, "params");
            return StringService.super.getString(resourceKey, params);
        }

        @Deprecated
        public static String getTranslation(StringService stringService, StringKeyV2 stringKey, List<String> list) {
            Intrinsics.checkNotNullParameter(stringKey, "stringKey");
            return StringService.super.getTranslation(stringKey, list);
        }

        @Deprecated
        public static String getTranslation(StringService stringService, Long l2, StringKeyV2 stringKey, List<String> list) {
            Intrinsics.checkNotNullParameter(stringKey, "stringKey");
            return StringService.super.getTranslation(l2, stringKey, list);
        }

        @Deprecated
        public static String getTranslation(StringService stringService, Long l2, String key, List<String> list) {
            Intrinsics.checkNotNullParameter(key, "key");
            return StringService.super.getTranslation(l2, key, list);
        }

        @Deprecated
        public static String getTranslation(StringService stringService, String stringKey, List<String> list) {
            Intrinsics.checkNotNullParameter(stringKey, "stringKey");
            return StringService.super.getTranslation(stringKey, list);
        }

        @Deprecated
        public static boolean hasKey(StringService stringService, String resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.hasKey(resourceKey);
        }

        @Deprecated
        public static boolean hasNonEmptyValue(StringService stringService, String resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.hasNonEmptyValue(resourceKey);
        }

        @Deprecated
        public static boolean hasResource(StringService stringService, StringKeyV2 resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.hasResource(resourceKey);
        }

        @Deprecated
        public static void logAndRecordError(StringService stringService, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(message, "message");
            StringService.super.logAndRecordError(message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void logAndRecordError(StringService stringService, Throwable th, String str, String str2, String str3, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2, Function0<String> messageLambda) {
            Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
            StringService.super.logAndRecordError(th, str, str2, str3, map, map2, messageLambda);
        }

        @Deprecated
        /* JADX INFO: renamed from: logAndRecordTimeout-SxA4cEA, reason: not valid java name */
        public static void m19249logAndRecordTimeoutSxA4cEA(StringService stringService, String message, String responseTopic, long j2) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
            StringService.super.mo15929logAndRecordTimeoutSxA4cEA(message, responseTopic, j2);
        }

        @Deprecated
        public static void logAndRecordWarn(StringService stringService, String message, Throwable th, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2) {
            Intrinsics.checkNotNullParameter(message, "message");
            StringService.super.logAndRecordWarn(message, th, str, str2, str3, str4, str5, map, map2);
        }

        @Deprecated
        public static void logAndRecordWarn(StringService stringService, Throwable th, String str, String str2, String str3, Map<EventAttributes, String> map, Map<EventMetrics, Double> map2, Function0<String> messageLambda) {
            Intrinsics.checkNotNullParameter(messageLambda, "messageLambda");
            StringService.super.logAndRecordWarn(th, str, str2, str3, map, map2, messageLambda);
        }

        @Deprecated
        public static void recordInvalidTranslation(StringService stringService, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            StringService.super.recordInvalidTranslation(key);
        }

        @Deprecated
        public static String replace(StringService stringService, String resource, List<String> list) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return StringService.super.replace(resource, list);
        }

        @Deprecated
        public static void setLocale(StringService stringService, String languageTag) {
            Intrinsics.checkNotNullParameter(languageTag, "languageTag");
            StringService.super.setLocale(languageTag);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getPlural$default(StringService stringService, long j2, String str, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlural");
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        return stringService.getPlural(j2, str, (List<String>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getTranslation$default(StringService stringService, StringKeyV2 stringKeyV2, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslation");
        }
        if ((i2 & 2) != 0) {
            list = null;
        }
        return stringService.getTranslation(stringKeyV2, (List<String>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getTranslation$default(StringService stringService, Long l2, StringKeyV2 stringKeyV2, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslation");
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        return stringService.getTranslation(l2, stringKeyV2, (List<String>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getTranslation$default(StringService stringService, Long l2, String str, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslation");
        }
        if ((i2 & 4) != 0) {
            list = null;
        }
        return stringService.getTranslation(l2, str, (List<String>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ String getTranslation$default(StringService stringService, String str, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslation");
        }
        if ((i2 & 2) != 0) {
            list = null;
        }
        return stringService.getTranslation(str, (List<String>) list);
    }

    Locale getLocale();

    default String getPlural(long num, StringKeyV2 pluralStringKey, String... params) {
        Intrinsics.checkNotNullParameter(pluralStringKey, "pluralStringKey");
        Intrinsics.checkNotNullParameter(params, "params");
        return getPlural(num, pluralStringKey.getValue(), ArraysKt___ArraysJvmKt.asList(params));
    }

    String getPlural(long num, String pluralStringKey, List<String> params);

    default String getString(StringKeyV2 key, String... params) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        return getString(key.getValue(), ArraysKt___ArraysJvmKt.asList(params));
    }

    default String getTranslation(StringKeyV2 stringKey, List<String> parameters) {
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        return getTranslation(stringKey.getValue(), parameters);
    }

    default String getTranslation(Long num, StringKeyV2 stringKey, List<String> params) {
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        return getTranslation(num, stringKey.getValue(), params);
    }

    default String getTranslation(Long num, String key, List<String> params) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (num == null || !hasPluralResource(key)) ? getString(key, params) : getPlural(num.longValue(), key, params);
    }

    default String getTranslation(String stringKey, List<String> parameters) {
        String str;
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        return getTranslation((parameters == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) parameters)) == null) ? null : StringsKt__StringNumberConversionsKt.toLongOrNull(str), stringKey, parameters);
    }

    boolean hasPluralResource(String resourceKey);

    default boolean hasResource(StringKeyV2 resourceKey) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        return hasResource(resourceKey.getValue());
    }

    boolean hasResource(String resourceKey);

    void setData(StringsV2 data);

    default void setLocale(String languageTag) {
        Intrinsics.checkNotNullParameter(languageTag, "languageTag");
        Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        setLocale(localeForLanguageTag);
    }

    void setLocale(Locale locale);
}
