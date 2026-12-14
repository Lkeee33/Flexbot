package com.amazon.rabbit.androidPokedexLibrary.services;

import com.amazon.eva.core.config.secsv2.model.Keys;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalLocalString;
import com.amazon.rabbit.lapin.stringservice.StringServiceBase;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringService.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J=\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u000e\"\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bH&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/services/StringService;", "Lcom/amazon/rabbit/lapin/stringservice/StringServiceBase;", "setup", "", "localStrings", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalLocalString;", "getPlural", "", Keys.NUM, "", "singularStringKey", "pluralStringKey", "params", "", "(ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "formatDueDate", InquiryField.DateField.TYPE, "Ljava/util/Date;", "localeString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StringService extends StringServiceBase {

    /* JADX INFO: compiled from: StringService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String checkResultAndReplace(StringService stringService, String resourceKey, List<String> list, String str) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return StringService.super.checkResultAndReplace(resourceKey, list, str);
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
        public static void recordInvalidTranslation(StringService stringService, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            StringService.super.recordInvalidTranslation(key);
        }

        @Deprecated
        public static String replace(StringService stringService, String resource, List<String> list) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            return StringService.super.replace(resource, list);
        }
    }

    String formatDueDate(Date date, String localeString);

    String getPlural(int num, String singularStringKey, String pluralStringKey, String... params);

    void setup(List<LearningPortalLocalString> localStrings);
}
