package kotlinx.datetime;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.time.DayOfWeek;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DayOfWeek.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class DayOfWeekKt {

    /* JADX INFO: compiled from: DayOfWeek.kt */
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<DayOfWeek> entries$0 = EnumEntriesKt.enumEntries(DayOfWeek.values());
    }

    public static final DayOfWeek DayOfWeek(int i2) {
        if (1 > i2 || i2 >= 8) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Expected ISO day-of-week number in 1..7, got ").toString());
        }
        return EntriesMappings.entries$0.get(i2 - 1);
    }

    public static final int getIsoDayNumber(DayOfWeek dayOfWeek) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "<this>");
        return dayOfWeek.ordinal() + 1;
    }
}
