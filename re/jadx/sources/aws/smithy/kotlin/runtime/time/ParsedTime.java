package aws.smithy.kotlin.runtime.time;

import a.F$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: Parsers.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ParsedTime {
    public final int hour;
    public final int min;
    public final int ns;
    public final int offsetSec;
    public final int sec;

    public ParsedTime(int i2, int i3, int i4, int i5, int i6) {
        this.hour = i2;
        this.min = i3;
        this.sec = i4;
        this.ns = i5;
        this.offsetSec = i6;
    }

    public static ParsedTime copy$default(ParsedTime parsedTime, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = parsedTime.hour;
        }
        if ((i7 & 2) != 0) {
            i3 = parsedTime.min;
        }
        if ((i7 & 4) != 0) {
            i4 = parsedTime.sec;
        }
        if ((i7 & 8) != 0) {
            i5 = parsedTime.ns;
        }
        if ((i7 & 16) != 0) {
            i6 = parsedTime.offsetSec;
        }
        int i8 = i6;
        parsedTime.getClass();
        int i9 = i4;
        return new ParsedTime(i2, i3, i9, i5, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedTime)) {
            return false;
        }
        ParsedTime parsedTime = (ParsedTime) obj;
        return this.hour == parsedTime.hour && this.min == parsedTime.min && this.sec == parsedTime.sec && this.ns == parsedTime.ns && this.offsetSec == parsedTime.offsetSec;
    }

    public final int hashCode() {
        return Integer.hashCode(this.offsetSec) + F$$ExternalSyntheticOutline0.m(this.ns, F$$ExternalSyntheticOutline0.m(this.sec, F$$ExternalSyntheticOutline0.m(this.min, Integer.hashCode(this.hour) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedTime(hour=");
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
