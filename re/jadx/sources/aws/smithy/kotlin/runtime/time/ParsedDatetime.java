package aws.smithy.kotlin.runtime.time;

import a.F$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Parsers.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ParsedDatetime {
    public final int day;
    public final int hour;
    public final int min;
    public final int month;
    public final int ns;
    public final int offsetSec;
    public final int sec;
    public final int year;

    public ParsedDatetime(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.year = i2;
        this.month = i3;
        this.day = i4;
        this.hour = i5;
        this.min = i6;
        this.sec = i7;
        this.ns = i8;
        this.offsetSec = i9;
    }

    public static ParsedDatetime copy$default(ParsedDatetime parsedDatetime, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i2 = parsedDatetime.year;
        }
        if ((i10 & 2) != 0) {
            i3 = parsedDatetime.month;
        }
        if ((i10 & 4) != 0) {
            i4 = parsedDatetime.day;
        }
        if ((i10 & 8) != 0) {
            i5 = parsedDatetime.hour;
        }
        if ((i10 & 16) != 0) {
            i6 = parsedDatetime.min;
        }
        if ((i10 & 32) != 0) {
            i7 = parsedDatetime.sec;
        }
        if ((i10 & 64) != 0) {
            i8 = parsedDatetime.ns;
        }
        if ((i10 & 128) != 0) {
            i9 = parsedDatetime.offsetSec;
        }
        int i11 = i9;
        parsedDatetime.getClass();
        int i12 = i7;
        int i13 = i8;
        int i14 = i6;
        int i15 = i4;
        return new ParsedDatetime(i2, i3, i15, i5, i14, i12, i13, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedDatetime)) {
            return false;
        }
        ParsedDatetime parsedDatetime = (ParsedDatetime) obj;
        return this.year == parsedDatetime.year && this.month == parsedDatetime.month && this.day == parsedDatetime.day && this.hour == parsedDatetime.hour && this.min == parsedDatetime.min && this.sec == parsedDatetime.sec && this.ns == parsedDatetime.ns && this.offsetSec == parsedDatetime.offsetSec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.offsetSec) + F$$ExternalSyntheticOutline0.m(this.ns, F$$ExternalSyntheticOutline0.m(this.sec, F$$ExternalSyntheticOutline0.m(this.min, F$$ExternalSyntheticOutline0.m(this.hour, F$$ExternalSyntheticOutline0.m(this.day, F$$ExternalSyntheticOutline0.m(this.month, Integer.hashCode(this.year) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedDatetime(year=");
        sb.append(this.year);
        sb.append(", month=");
        sb.append(this.month);
        sb.append(", day=");
        sb.append(this.day);
        sb.append(", hour=");
        sb.append(this.hour);
        sb.append(", min=");
        sb.append(this.min);
        sb.append(", sec=");
        sb.append(this.sec);
        sb.append(", ns=");
        sb.append(this.ns);
        sb.append(", offsetSec=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.offsetSec, ')');
    }
}
