package com.amazon.rabbit.activityhub.extensions;

import com.amazon.rabbit.lapin.stringservice.StringService;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringServiceExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"getFormattedDate", "", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "dateTime", "Ljava/time/ZonedDateTime;", "format", "Lcom/amazon/rabbit/activityhub/extensions/ActivityHubDateFormat;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringServiceExtKt {
    public static final String getFormattedDate(StringService stringService, ZonedDateTime dateTime, ActivityHubDateFormat format) {
        Intrinsics.checkNotNullParameter(stringService, "<this>");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(format, "format");
        return com.amazon.rabbit.lapin.stringservice.StringServiceExtKt.getFormattedDate(stringService, dateTime, format.getSkeleton());
    }
}
