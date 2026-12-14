package org.joda.time.field;

import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.ReadablePartial;

/* JADX INFO: loaded from: classes21.dex */
public abstract class BaseDateTimeField extends DateTimeField {
    private final DateTimeFieldType iType;

    public BaseDateTimeField(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.iType = dateTimeFieldType;
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j2, int i2) {
        return getDurationField().add(j2, i2);
    }

    @Override // org.joda.time.DateTimeField
    public long add(long j2, long j3) {
        return getDurationField().add(j2, j3);
    }

    @Override // org.joda.time.DateTimeField
    public int[] add(ReadablePartial readablePartial, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        DateTimeField field = null;
        while (i3 > 0) {
            int maximumValue = getMaximumValue(readablePartial, iArr);
            long j2 = iArr[i2] + i3;
            if (j2 <= maximumValue) {
                iArr[i2] = (int) j2;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    throw new IllegalArgumentException("Maximum value exceeded for add");
                }
                field = readablePartial.getField(i2 - 1);
                if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                    throw new IllegalArgumentException("Fields invalid for add");
                }
            }
            i3 -= (maximumValue + 1) - iArr[i2];
            iArr = field.add(readablePartial, i2 - 1, iArr, 1);
            iArr[i2] = getMinimumValue(readablePartial, iArr);
        }
        while (i3 < 0) {
            int minimumValue = getMinimumValue(readablePartial, iArr);
            long j3 = iArr[i2] + i3;
            if (j3 >= minimumValue) {
                iArr[i2] = (int) j3;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    throw new IllegalArgumentException("Maximum value exceeded for add");
                }
                field = readablePartial.getField(i2 - 1);
                if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                    throw new IllegalArgumentException("Fields invalid for add");
                }
            }
            i3 -= (minimumValue - 1) - iArr[i2];
            iArr = field.add(readablePartial, i2 - 1, iArr, -1);
            iArr[i2] = getMaximumValue(readablePartial, iArr);
        }
        return set(readablePartial, i2, iArr, iArr[i2]);
    }

    @Override // org.joda.time.DateTimeField
    public long addWrapField(long j2, int i2) {
        return set(j2, FieldUtils.getWrappedValue(get(j2), i2, getMinimumValue(j2), getMaximumValue(j2)));
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapField(ReadablePartial readablePartial, int i2, int[] iArr, int i3) {
        return set(readablePartial, i2, iArr, FieldUtils.getWrappedValue(iArr[i2], i3, getMinimumValue(readablePartial), getMaximumValue(readablePartial)));
    }

    @Override // org.joda.time.DateTimeField
    public int[] addWrapPartial(ReadablePartial readablePartial, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            return iArr;
        }
        DateTimeField field = null;
        while (i3 > 0) {
            int maximumValue = getMaximumValue(readablePartial, iArr);
            int i4 = iArr[i2];
            long j2 = i4 + i3;
            if (j2 <= maximumValue) {
                iArr[i2] = (int) j2;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    i3 -= (maximumValue + 1) - i4;
                    iArr[i2] = getMinimumValue(readablePartial, iArr);
                } else {
                    field = readablePartial.getField(i2 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                }
            }
            i3 -= (maximumValue + 1) - iArr[i2];
            iArr = field.addWrapPartial(readablePartial, i2 - 1, iArr, 1);
            iArr[i2] = getMinimumValue(readablePartial, iArr);
        }
        while (i3 < 0) {
            int minimumValue = getMinimumValue(readablePartial, iArr);
            int i5 = iArr[i2];
            long j3 = i5 + i3;
            if (j3 >= minimumValue) {
                iArr[i2] = (int) j3;
                break;
            }
            if (field == null) {
                if (i2 == 0) {
                    i3 -= (minimumValue - 1) - i5;
                    iArr[i2] = getMaximumValue(readablePartial, iArr);
                } else {
                    field = readablePartial.getField(i2 - 1);
                    if (getRangeDurationField().getType() != field.getDurationField().getType()) {
                        throw new IllegalArgumentException("Fields invalid for add");
                    }
                }
            }
            i3 -= (minimumValue - 1) - iArr[i2];
            iArr = field.addWrapPartial(readablePartial, i2 - 1, iArr, -1);
            iArr[i2] = getMaximumValue(readablePartial, iArr);
        }
        return set(readablePartial, i2, iArr, iArr[i2]);
    }

    public int convertText(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new IllegalFieldValueException(getType(), str);
        }
    }

    @Override // org.joda.time.DateTimeField
    public abstract int get(long j2);

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(int i2, Locale locale) {
        return getAsText(i2, locale);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsShortText(long j2) {
        return getAsShortText(j2, (Locale) null);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(long j2, Locale locale) {
        return getAsShortText(get(j2), locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsShortText(ReadablePartial readablePartial, int i2, Locale locale) {
        return getAsShortText(i2, locale);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsShortText(ReadablePartial readablePartial, Locale locale) {
        return getAsShortText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(int i2, Locale locale) {
        return Integer.toString(i2);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsText(long j2) {
        return getAsText(j2, (Locale) null);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(long j2, Locale locale) {
        return getAsText(get(j2), locale);
    }

    @Override // org.joda.time.DateTimeField
    public String getAsText(ReadablePartial readablePartial, int i2, Locale locale) {
        return getAsText(i2, locale);
    }

    @Override // org.joda.time.DateTimeField
    public final String getAsText(ReadablePartial readablePartial, Locale locale) {
        return getAsText(readablePartial, readablePartial.get(getType()), locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getDifference(long j2, long j3) {
        return getDurationField().getDifference(j2, j3);
    }

    @Override // org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j2, long j3) {
        return getDurationField().getDifferenceAsLong(j2, j3);
    }

    @Override // org.joda.time.DateTimeField
    public abstract DurationField getDurationField();

    @Override // org.joda.time.DateTimeField
    public int getLeapAmount(long j2) {
        return 0;
    }

    @Override // org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return null;
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumShortTextLength(Locale locale) {
        return getMaximumTextLength(locale);
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumTextLength(Locale locale) {
        int maximumValue = getMaximumValue();
        if (maximumValue >= 0) {
            if (maximumValue < 10) {
                return 1;
            }
            if (maximumValue < 100) {
                return 2;
            }
            if (maximumValue < 1000) {
                return 3;
            }
        }
        return Integer.toString(maximumValue).length();
    }

    @Override // org.joda.time.DateTimeField
    public abstract int getMaximumValue();

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(long j2) {
        return getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial) {
        return getMaximumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMaximumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMaximumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public abstract int getMinimumValue();

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(long j2) {
        return getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial) {
        return getMinimumValue();
    }

    @Override // org.joda.time.DateTimeField
    public int getMinimumValue(ReadablePartial readablePartial, int[] iArr) {
        return getMinimumValue(readablePartial);
    }

    @Override // org.joda.time.DateTimeField
    public final String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DateTimeField
    public abstract DurationField getRangeDurationField();

    @Override // org.joda.time.DateTimeField
    public final DateTimeFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLeap(long j2) {
        return false;
    }

    @Override // org.joda.time.DateTimeField
    public final boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.DateTimeField
    public long remainder(long j2) {
        return j2 - roundFloor(j2);
    }

    @Override // org.joda.time.DateTimeField
    public long roundCeiling(long j2) {
        long jRoundFloor = roundFloor(j2);
        return jRoundFloor != j2 ? add(jRoundFloor, 1) : j2;
    }

    @Override // org.joda.time.DateTimeField
    public abstract long roundFloor(long j2);

    @Override // org.joda.time.DateTimeField
    public long roundHalfCeiling(long j2) {
        long jRoundFloor = roundFloor(j2);
        long jRoundCeiling = roundCeiling(j2);
        return jRoundCeiling - j2 <= j2 - jRoundFloor ? jRoundCeiling : jRoundFloor;
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfEven(long j2) {
        long jRoundFloor = roundFloor(j2);
        long jRoundCeiling = roundCeiling(j2);
        long j3 = j2 - jRoundFloor;
        long j4 = jRoundCeiling - j2;
        return (j3 >= j4 && (j4 < j3 || (get(jRoundCeiling) & 1) == 0)) ? jRoundCeiling : jRoundFloor;
    }

    @Override // org.joda.time.DateTimeField
    public long roundHalfFloor(long j2) {
        long jRoundFloor = roundFloor(j2);
        long jRoundCeiling = roundCeiling(j2);
        return j2 - jRoundFloor <= jRoundCeiling - j2 ? jRoundFloor : jRoundCeiling;
    }

    @Override // org.joda.time.DateTimeField
    public abstract long set(long j2, int i2);

    @Override // org.joda.time.DateTimeField
    public final long set(long j2, String str) {
        return set(j2, str, null);
    }

    @Override // org.joda.time.DateTimeField
    public long set(long j2, String str, Locale locale) {
        return set(j2, convertText(str, locale));
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i2, int[] iArr, int i3) {
        FieldUtils.verifyValueBounds(this, i3, getMinimumValue(readablePartial, iArr), getMaximumValue(readablePartial, iArr));
        iArr[i2] = i3;
        while (true) {
            i2++;
            if (i2 >= readablePartial.size()) {
                return iArr;
            }
            DateTimeField field = readablePartial.getField(i2);
            if (iArr[i2] > field.getMaximumValue(readablePartial, iArr)) {
                iArr[i2] = field.getMaximumValue(readablePartial, iArr);
            }
            if (iArr[i2] < field.getMinimumValue(readablePartial, iArr)) {
                iArr[i2] = field.getMinimumValue(readablePartial, iArr);
            }
        }
    }

    @Override // org.joda.time.DateTimeField
    public int[] set(ReadablePartial readablePartial, int i2, int[] iArr, String str, Locale locale) {
        return set(readablePartial, i2, iArr, convertText(str, locale));
    }

    @Override // org.joda.time.DateTimeField
    public String toString() {
        return "DateTimeField[" + getName() + AbstractJsonLexerKt.END_LIST;
    }
}
