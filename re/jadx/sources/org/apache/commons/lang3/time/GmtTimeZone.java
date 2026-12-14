package org.apache.commons.lang3.time;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import java.util.Date;
import java.util.TimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes20.dex */
public final class GmtTimeZone extends TimeZone {
    private static final int HOURS_PER_DAY = 24;
    private static final int MILLISECONDS_PER_MINUTE = 60000;
    private static final int MINUTES_PER_HOUR = 60;
    static final long serialVersionUID = 1;
    public final int offset;
    public final String zoneId;

    public GmtTimeZone(boolean z2, int i2, int i3) {
        if (i2 >= 24) {
            throw new IllegalArgumentException(LocusIdCompat$$ExternalSyntheticOutline0.m(i2, " hours out of range"));
        }
        if (i3 >= 60) {
            throw new IllegalArgumentException(LocusIdCompat$$ExternalSyntheticOutline0.m(i3, " minutes out of range"));
        }
        int iM = ExifInterface$$ExternalSyntheticOutline0.m(i2, 60, i3, 60000);
        this.offset = z2 ? -iM : iM;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(9, "GMT");
        sbM.append(z2 ? '-' : '+');
        StringBuilder sbTwoDigits = twoDigits(sbM, i2);
        sbTwoDigits.append(AbstractJsonLexerKt.COLON);
        this.zoneId = twoDigits(sbTwoDigits, i3).toString();
    }

    private static StringBuilder twoDigits(StringBuilder sb, int i2) {
        sb.append((char) ((i2 / 10) + 48));
        sb.append((char) ((i2 % 10) + 48));
        return sb;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GmtTimeZone) {
            return this.zoneId == ((GmtTimeZone) obj).zoneId;
        }
        return false;
    }

    @Override // java.util.TimeZone
    public final String getID() {
        return this.zoneId;
    }

    @Override // java.util.TimeZone
    public final int getOffset(int i2, int i3, int i4, int i5, int i6, int i7) {
        return this.offset;
    }

    @Override // java.util.TimeZone
    public final int getRawOffset() {
        return this.offset;
    }

    public final int hashCode() {
        return this.offset;
    }

    @Override // java.util.TimeZone
    public final boolean inDaylightTime(Date date) {
        return false;
    }

    @Override // java.util.TimeZone
    public final void setRawOffset(int i2) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[GmtTimeZone id=\"");
        sb.append(this.zoneId);
        sb.append("\",offset=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.offset, AbstractJsonLexerKt.END_LIST);
    }

    @Override // java.util.TimeZone
    public final boolean useDaylightTime() {
        return false;
    }
}
