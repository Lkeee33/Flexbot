package com.amazon.rabbit.lapin.stringservice;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.lapin.metric.MetricsService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: StringServiceBase.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\"\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000eH\u0016J-\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u000f\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J,\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000eH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/StringServiceBase;", "", "metricsService", "Lcom/amazon/rabbit/lapin/metric/MetricsService;", "getMetricsService", "()Lcom/amazon/rabbit/lapin/metric/MetricsService;", "getBaseString", "", "resourceKey", "hasKey", "", "hasNonEmptyValue", "getString", "params", "", "", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "recordInvalidTranslation", "", "key", "checkResultAndReplace", "result", "replace", "resource", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StringServiceBase {

    /* JADX INFO: compiled from: StringServiceBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String checkResultAndReplace(StringServiceBase stringServiceBase, String resourceKey, List<String> list, String str) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringServiceBase.super.checkResultAndReplace(resourceKey, list, str);
        }

        @Deprecated
        public static String getString(StringServiceBase stringServiceBase, String resourceKey, List<String> list) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringServiceBase.super.getString(resourceKey, list);
        }

        @Deprecated
        public static String getString(StringServiceBase stringServiceBase, String resourceKey, String... params) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            Intrinsics.checkNotNullParameter(params, "params");
            return StringServiceBase.super.getString(resourceKey, params);
        }

        @Deprecated
        public static boolean hasKey(StringServiceBase stringServiceBase, String resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringServiceBase.super.hasKey(resourceKey);
        }

        @Deprecated
        public static boolean hasNonEmptyValue(StringServiceBase stringServiceBase, String resourceKey) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringServiceBase.super.hasNonEmptyValue(resourceKey);
        }

        @Deprecated
        public static void recordInvalidTranslation(StringServiceBase stringServiceBase, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            StringServiceBase.super.recordInvalidTranslation(key);
        }

        @Deprecated
        public static String replace(StringServiceBase stringServiceBase, String resource, List<String> list) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return StringServiceBase.super.replace(resource, list);
        }
    }

    default String checkResultAndReplace(String resourceKey, List<String> params, String result) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        if (result != null) {
            return replace(result, params);
        }
        recordInvalidTranslation(resourceKey);
        return resourceKey;
    }

    String getBaseString(String resourceKey);

    MetricsService getMetricsService();

    default String getString(String resourceKey, List<String> params) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        return checkResultAndReplace(resourceKey, params, getBaseString(resourceKey));
    }

    default String getString(String resourceKey, String... params) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        Intrinsics.checkNotNullParameter(params, "params");
        return getString(resourceKey, ArraysKt___ArraysJvmKt.asList(params));
    }

    default boolean hasKey(String resourceKey) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        return getBaseString(resourceKey) != null;
    }

    default boolean hasNonEmptyValue(String resourceKey) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        String baseString = getBaseString(resourceKey);
        return baseString != null && baseString.length() > 0;
    }

    default void recordInvalidTranslation(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getMetricsService().recordInvalidTranslation(key);
    }

    default String replace(String resource, List<String> params) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (params == null) {
            return resource;
        }
        int size = params.size();
        int i2 = 0;
        String strReplace$default = resource;
        while (i2 < size) {
            int i3 = i2 + 1;
            String strM = Transition$$ExternalSyntheticLambda2.m(i3, "${", VectorFormat.DEFAULT_SUFFIX);
            String str = params.get(i2);
            if (str == null) {
                str = "";
            }
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, strM, str, false, 4, (Object) null);
            i2 = i3;
        }
        return strReplace$default;
    }
}
