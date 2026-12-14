package aws.smithy.kotlin.runtime.time;

import a.F$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Parsers.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ParsedDate {
    public final int day;
    public final int month;
    public final int year;

    public ParsedDate(int i2, int i3, int i4) {
        this.year = i2;
        this.month = i3;
        this.day = i4;
    }

    public static ParsedDate copy$default(ParsedDate parsedDate, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = parsedDate.year;
        }
        if ((i5 & 2) != 0) {
            i3 = parsedDate.month;
        }
        if ((i5 & 4) != 0) {
            i4 = parsedDate.day;
        }
        parsedDate.getClass();
        return new ParsedDate(i2, i3, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedDate)) {
            return false;
        }
        ParsedDate parsedDate = (ParsedDate) obj;
        return this.year == parsedDate.year && this.month == parsedDate.month && this.day == parsedDate.day;
    }

    public final int hashCode() {
        return Integer.hashCode(this.day) + F$$ExternalSyntheticOutline0.m(this.month, Integer.hashCode(this.year) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedDate(year=");
        sb.append(this.year);
        sb.append(", month=");
        sb.append(this.month);
        sb.append(", day=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.day, ')');
    }
}
