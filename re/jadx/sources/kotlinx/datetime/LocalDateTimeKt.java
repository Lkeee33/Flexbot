package kotlinx.datetime;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.DateTimeFormat;

/* JADX INFO: compiled from: LocalDateTime.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LocalDateTimeKt {
    public static final String format(LocalDateTime localDateTime, DateTimeFormat<LocalDateTime> format) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return format.format(localDateTime);
    }

    public static final DateTimeFormat<LocalDateTime> getIsoDateTimeFormat() {
        LocalDateTime.Formats.INSTANCE.getClass();
        return LocalDateTime.Formats.getISO();
    }

    @Deprecated
    public static final LocalDateTime toLocalDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, str, null, 2, null);
    }
}
