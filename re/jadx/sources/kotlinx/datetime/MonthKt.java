package kotlinx.datetime;

import java.time.Month;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Month.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class MonthKt {

    /* JADX INFO: compiled from: Month.kt */
    public /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries<Month> entries$0 = EnumEntriesKt.enumEntries(Month.values());
    }

    public static final Month Month(int i2) {
        if (1 > i2 || i2 >= 13) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return EntriesMappings.entries$0.get(i2 - 1);
    }

    public static final int getNumber(Month month) {
        Intrinsics.checkNotNullParameter(month, "<this>");
        return month.ordinal() + 1;
    }
}
