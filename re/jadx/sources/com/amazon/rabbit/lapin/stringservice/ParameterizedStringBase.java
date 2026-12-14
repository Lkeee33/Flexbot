package com.amazon.rabbit.lapin.stringservice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParameterizedString.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/ParameterizedStringBase;", "", "getTranslation", "", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "toLongOrNull", "", "(Lcom/amazon/rabbit/lapin/stringservice/StringService;)Ljava/lang/Long;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ParameterizedStringBase {

    /* JADX INFO: compiled from: ParameterizedString.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Long toLongOrNull(ParameterizedStringBase parameterizedStringBase, StringService stringService) {
            Intrinsics.checkNotNullParameter(stringService, "stringService");
            return ParameterizedStringBase.super.toLongOrNull(stringService);
        }
    }

    String getTranslation(StringService stringService);

    default Long toLongOrNull(StringService stringService) {
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        return null;
    }
}
