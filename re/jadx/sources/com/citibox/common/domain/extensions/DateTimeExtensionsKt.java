package com.citibox.common.domain.extensions;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateTimeExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"toLocalTimeZone", "Ljava/time/LocalDateTime;", "kotlin.jvm.PlatformType", "zoneId", "Ljava/time/ZoneId;", "Ljava/time/OffsetDateTime;", "kotlin-common-domain"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DateTimeExtensionsKt {
    public static final LocalDateTime toLocalTimeZone(LocalDateTime localDateTime, ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        OffsetDateTime offsetDateTimeOf = OffsetDateTime.of(localDateTime, ZoneOffset.UTC);
        Intrinsics.checkNotNullExpressionValue(offsetDateTimeOf, "of(...)");
        return toLocalTimeZone(offsetDateTimeOf, zoneId);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.time.LocalDateTime] */
    public static final LocalDateTime toLocalTimeZone(OffsetDateTime offsetDateTime, ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(offsetDateTime, "<this>");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return offsetDateTime.atZoneSameInstant(zoneId).toLocalDateTime();
    }

    public static /* synthetic */ LocalDateTime toLocalTimeZone$default(LocalDateTime localDateTime, ZoneId zoneId, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return toLocalTimeZone(localDateTime, zoneId);
    }

    public static /* synthetic */ LocalDateTime toLocalTimeZone$default(OffsetDateTime offsetDateTime, ZoneId zoneId, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return toLocalTimeZone(offsetDateTime, zoneId);
    }
}
