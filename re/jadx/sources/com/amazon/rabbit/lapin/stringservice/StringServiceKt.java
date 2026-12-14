package com.amazon.rabbit.lapin.stringservice;

import com.amazon.eva.core.config.secsv2.model.Keys;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringService.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0007\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\b\u001a7\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\t2\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0007\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"getPlural", "", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", Keys.NUM, "", "pluralStringKey", "params", "", "(Lcom/amazon/rabbit/lapin/stringservice/StringService;ILjava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "(Lcom/amazon/rabbit/lapin/stringservice/StringService;ILcom/amazon/rabbit/lapin/stringservice/StringKeyV2;[Ljava/lang/String;)Ljava/lang/String;", "LapinCommon-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringServiceKt {
    public static final String getPlural(StringService stringService, int i2, StringKeyV2 pluralStringKey, String... params) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(pluralStringKey, "pluralStringKey");
        Intrinsics.checkNotNullParameter(params, "params");
        return stringService.getPlural(i2, pluralStringKey, (String[]) Arrays.copyOf(params, params.length));
    }

    public static final String getPlural(StringService stringService, int i2, String pluralStringKey, String... params) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(pluralStringKey, "pluralStringKey");
        Intrinsics.checkNotNullParameter(params, "params");
        return stringService.getPlural(i2, pluralStringKey, ArraysKt___ArraysJvmKt.asList(params));
    }
}
