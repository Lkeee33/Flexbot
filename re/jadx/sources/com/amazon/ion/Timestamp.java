package com.amazon.ion;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.impl._Private_Utils;
import com.amazon.ion.util.IonTextUtils;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes24.dex */
public final class Timestamp implements Cloneable, Comparable<Timestamp> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean APPLY_OFFSET_NO = false;
    private static final boolean APPLY_OFFSET_YES = true;
    private static final boolean CHECK_FRACTION_NO = false;
    private static final boolean CHECK_FRACTION_YES = true;
    public static final int DEFAULT_MAXIMUM_DIGITS_TEXT = 10000;
    static final int END_OF_DAY = 10;
    static final int END_OF_MINUTES = 16;
    static final int END_OF_MONTH = 7;
    static final int END_OF_SECONDS = 19;
    static final int END_OF_YEAR = 4;
    private static final int FLAG_DAY = 4;
    private static final int FLAG_MINUTE = 8;
    private static final int FLAG_MONTH = 2;
    private static final int FLAG_SECOND = 16;
    private static final int FLAG_YEAR = 1;
    static final long MAXIMUM_TIMESTAMP_IN_EPOCH_SECONDS = 253402300800L;
    static final long MINIMUM_TIMESTAMP_IN_EPOCH_SECONDS = -62135769600L;
    private static final int NO_DAY = 0;
    private static final BigDecimal NO_FRACTIONAL_SECONDS = null;
    private static final int NO_HOURS = 0;
    private static final int NO_MINUTES = 0;
    private static final int NO_MONTH = 0;
    private static final int NO_SECONDS = 0;
    static final String NULL_TIMESTAMP_IMAGE = "null.timestamp";
    private byte _day;
    private BigDecimal _fraction;
    private byte _hour;
    private byte _minute;
    private byte _month;
    private Integer _offset;
    private Precision _precision;
    private byte _second;
    private short _year;
    static final long MINIMUM_TIMESTAMP_IN_MILLIS = -62135769600000L;
    static final BigDecimal MINIMUM_TIMESTAMP_IN_MILLIS_DECIMAL = new BigDecimal(MINIMUM_TIMESTAMP_IN_MILLIS);
    static final long MAXIMUM_TIMESTAMP_IN_MILLIS = 253402300800000L;
    static final BigDecimal MAXIMUM_ALLOWED_TIMESTAMP_IN_MILLIS_DECIMAL = new BigDecimal(MAXIMUM_TIMESTAMP_IN_MILLIS);
    public static final Integer UNKNOWN_OFFSET = null;
    public static final Integer UTC_OFFSET = 0;
    private static final int HASH_SIGNATURE = 1021414227;
    private static final int[] LEAP_DAYS_IN_MONTH = {0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final int[] NORMAL_DAYS_IN_MONTH = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    static final int LEN_OF_NULL_IMAGE = 14;

    /* JADX INFO: renamed from: com.amazon.ion.Timestamp$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$Timestamp$Precision;

        static {
            int[] iArr = new int[Precision.values().length];
            $SwitchMap$com$amazon$ion$Timestamp$Precision = iArr;
            try {
                iArr[Precision.FRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Precision.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Precision.MINUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Precision.DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Precision.MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Precision.YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum Precision {
        YEAR(1),
        MONTH(3),
        DAY(7),
        MINUTE(15),
        SECOND(31),
        FRACTION(31);

        private final int flags;

        Precision(int i2) {
            this.flags = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean alwaysUnknownOffset() {
            return ordinal() <= DAY.ordinal();
        }

        public boolean includes(Precision precision) {
            switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[precision.ordinal()]) {
                case 1:
                case 2:
                    return (this.flags & 16) != 0;
                case 3:
                    return (this.flags & 8) != 0;
                case 4:
                    return (this.flags & 4) != 0;
                case 5:
                    return (this.flags & 2) != 0;
                case 6:
                    return (this.flags & 1) != 0;
                default:
                    throw new IllegalStateException("unrecognized precision" + precision);
            }
        }
    }

    private Timestamp(int i2) {
        this(Precision.YEAR, i2, 0, 0, 0, 0, 0, NO_FRACTIONAL_SECONDS, UNKNOWN_OFFSET, false, false);
    }

    private Timestamp(int i2, int i3) {
        this(Precision.MONTH, i2, i3, 0, 0, 0, 0, NO_FRACTIONAL_SECONDS, UNKNOWN_OFFSET, false, false);
    }

    @Deprecated
    public Timestamp(int i2, int i3, int i4) {
        this(Precision.DAY, i2, i3, i4, 0, 0, 0, NO_FRACTIONAL_SECONDS, UNKNOWN_OFFSET, false, false);
    }

    @Deprecated
    public Timestamp(int i2, int i3, int i4, int i5, int i6, int i7, Integer num) {
        this(Precision.SECOND, i2, i3, i4, i5, i6, i7, NO_FRACTIONAL_SECONDS, num, true, false);
    }

    @Deprecated
    public Timestamp(int i2, int i3, int i4, int i5, int i6, int i7, BigDecimal bigDecimal, Integer num) {
        this(Precision.SECOND, i2, i3, i4, i5, i6, i7, bigDecimal, num, true, true);
    }

    @Deprecated
    public Timestamp(int i2, int i3, int i4, int i5, int i6, Integer num) {
        this(Precision.MINUTE, i2, i3, i4, i5, i6, 0, NO_FRACTIONAL_SECONDS, num, true, false);
    }

    @Deprecated
    public Timestamp(long j2, Integer num) {
        this._month = (byte) 1;
        this._day = (byte) 1;
        if (j2 < MINIMUM_TIMESTAMP_IN_MILLIS || j2 >= MAXIMUM_TIMESTAMP_IN_MILLIS) {
            throwTimestampOutOfRangeError(Long.valueOf(j2));
        }
        set_fields_from_millis(j2);
        BigDecimal bigDecimalMovePointLeft = BigDecimal.valueOf(j2).movePointLeft(3);
        BigDecimal bigDecimalSubtract = bigDecimalMovePointLeft.subtract(bigDecimalMovePointLeft.setScale(0, RoundingMode.FLOOR));
        this._fraction = bigDecimalSubtract;
        this._precision = checkFraction(Precision.SECOND, bigDecimalSubtract);
        this._offset = num;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    private Timestamp(Precision precision, int i2, int i3, int i4, int i5, int i6, int i7, BigDecimal bigDecimal, Integer num, boolean z2, boolean z3) {
        boolean z4 = true;
        this._month = (byte) 1;
        this._day = (byte) 1;
        boolean z5 = false;
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[precision.ordinal()]) {
            case 1:
            case 2:
                if (bigDecimal == null) {
                    this._fraction = null;
                } else if (!z3) {
                    this._fraction = bigDecimal;
                } else if (bigDecimal.equals(BigDecimal.ZERO)) {
                    this._fraction = null;
                } else {
                    checkFraction(precision, bigDecimal);
                    this._fraction = bigDecimal;
                }
                this._second = checkAndCastSecond(i7);
                this._minute = checkAndCastMinute(i6);
                this._hour = checkAndCastHour(i5);
                this._offset = num;
                this._month = checkAndCastMonth(i3);
                z5 = z4;
                this._year = checkAndCastYear(i2);
                if (z5) {
                    this._day = checkAndCastDay(i4, i2, i3);
                }
                this._precision = precision;
                if (z2 || num == null) {
                    return;
                }
                apply_offset(num.intValue());
                return;
            case 3:
                this._minute = checkAndCastMinute(i6);
                this._hour = checkAndCastHour(i5);
                this._offset = num;
                this._month = checkAndCastMonth(i3);
                z5 = z4;
                this._year = checkAndCastYear(i2);
                if (z5) {
                    this._day = checkAndCastDay(i4, i2, i3);
                }
                this._precision = precision;
                if (z2) {
                    return;
                } else {
                    return;
                }
            case 4:
                this._month = checkAndCastMonth(i3);
                z5 = z4;
                this._year = checkAndCastYear(i2);
                if (z5) {
                    this._day = checkAndCastDay(i4, i2, i3);
                }
                this._precision = precision;
                if (z2) {
                    return;
                } else {
                    return;
                }
            case 5:
                z4 = false;
                this._month = checkAndCastMonth(i3);
                z5 = z4;
                this._year = checkAndCastYear(i2);
                if (z5) {
                    this._day = checkAndCastDay(i4, i2, i3);
                }
                this._precision = precision;
                if (z2) {
                    return;
                } else {
                    return;
                }
            case 6:
                this._year = checkAndCastYear(i2);
                if (z5) {
                    this._day = checkAndCastDay(i4, i2, i3);
                }
                this._precision = precision;
                if (z2) {
                    return;
                } else {
                    return;
                }
            default:
                throw new IllegalArgumentException("invalid Precision passed to constructor");
        }
    }

    private Timestamp(BigDecimal bigDecimal, Precision precision, Integer num) {
        this._month = (byte) 1;
        this._day = (byte) 1;
        if (bigDecimal.compareTo(MINIMUM_TIMESTAMP_IN_MILLIS_DECIMAL) < 0 || MAXIMUM_ALLOWED_TIMESTAMP_IN_MILLIS_DECIMAL.compareTo(bigDecimal) <= 0) {
            throwTimestampOutOfRangeError(bigDecimal);
        }
        set_fields_from_millis(isIntegralZero(bigDecimal) ? 0L : bigDecimal.longValue());
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[precision.ordinal()];
        if (i2 == 3) {
            this._second = (byte) 0;
        } else {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        this._month = (byte) 1;
                    }
                }
                this._day = (byte) 1;
            }
            this._hour = (byte) 0;
            this._minute = (byte) 0;
            this._second = (byte) 0;
        }
        this._offset = num;
        if (!precision.includes(Precision.SECOND) || bigDecimal.scale() <= -3) {
            this._fraction = null;
        } else {
            BigDecimal bigDecimalMovePointLeft = bigDecimal.movePointLeft(3);
            this._fraction = bigDecimalMovePointLeft.subtract(fastRoundZeroFloor(bigDecimalMovePointLeft));
        }
        this._precision = checkFraction(precision, this._fraction);
    }

    @Deprecated
    public Timestamp(BigDecimal bigDecimal, Integer num) {
        this._month = (byte) 1;
        this._day = (byte) 1;
        if (bigDecimal == null) {
            throw new NullPointerException("millis is null");
        }
        if (bigDecimal.compareTo(MINIMUM_TIMESTAMP_IN_MILLIS_DECIMAL) < 0 || MAXIMUM_ALLOWED_TIMESTAMP_IN_MILLIS_DECIMAL.compareTo(bigDecimal) < 0) {
            throwTimestampOutOfRangeError(bigDecimal);
        }
        set_fields_from_millis(isIntegralZero(bigDecimal) ? 0L : bigDecimal.longValue());
        if (bigDecimal.scale() <= -3) {
            this._precision = Precision.SECOND;
            this._fraction = null;
        } else {
            BigDecimal bigDecimalMovePointLeft = bigDecimal.movePointLeft(3);
            BigDecimal bigDecimalSubtract = bigDecimalMovePointLeft.subtract(fastRoundZeroFloor(bigDecimalMovePointLeft));
            this._fraction = bigDecimalSubtract;
            this._precision = checkFraction(Precision.SECOND, bigDecimalSubtract);
        }
        this._offset = num;
    }

    @Deprecated
    public Timestamp(Calendar calendar) {
        Precision precision;
        this._month = (byte) 1;
        this._day = (byte) 1;
        if (calendar.isSet(14) || calendar.isSet(13)) {
            precision = Precision.SECOND;
        } else if (calendar.isSet(11) || calendar.isSet(12)) {
            precision = Precision.MINUTE;
        } else if (calendar.isSet(5)) {
            precision = Precision.DAY;
        } else if (calendar.isSet(2)) {
            precision = Precision.MONTH;
        } else {
            if (!calendar.isSet(1)) {
                throw new IllegalArgumentException("Calendar has no fields set");
            }
            precision = Precision.YEAR;
        }
        set_fields_from_calendar(calendar, precision, true);
    }

    private Timestamp(Calendar calendar, Precision precision, BigDecimal bigDecimal, Integer num) {
        this._month = (byte) 1;
        this._day = (byte) 1;
        set_fields_from_calendar(calendar, precision, false);
        this._fraction = bigDecimal;
        if (num != null) {
            this._offset = num;
            apply_offset(num.intValue());
        }
    }

    private Timestamp addMillisForPrecision(long j2, Precision precision, boolean z2) {
        if (!z2 && j2 == 0 && this._precision == precision) {
            return this;
        }
        BigDecimal bigDecimalAdd = make_localtime().getDecimalMillis().add(BigDecimal.valueOf(j2));
        if (this._precision.includes(precision)) {
            precision = this._precision;
        }
        Timestamp timestamp = new Timestamp(bigDecimalAdd, precision, this._offset);
        int iMax = z2 ? 3 : 0;
        BigDecimal bigDecimal = this._fraction;
        if (bigDecimal != null) {
            iMax = Math.max(iMax, bigDecimal.scale());
        }
        BigDecimal bigDecimal2 = timestamp._fraction;
        if (bigDecimal2 != null) {
            timestamp._fraction = iMax == 0 ? null : bigDecimal2.setScale(iMax, RoundingMode.FLOOR);
        }
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            timestamp.apply_offset(this._offset.intValue());
        }
        return timestamp;
    }

    private Timestamp addMonthForPrecision(int i2, Precision precision) {
        Calendar calendarCalendarValue = calendarValue();
        calendarCalendarValue.add(2, i2);
        return new Timestamp(calendarCalendarValue, precision, this._fraction, this._offset);
    }

    private void apply_offset(int i2) {
        if (i2 == 0) {
            return;
        }
        if (i2 < -1440 || i2 > 1440) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "bad offset "));
        }
        int i3 = -i2;
        byte b2 = (byte) (i3 / 60);
        byte b3 = (byte) (i3 - (b2 * 60));
        if (i3 >= 0) {
            byte b4 = (byte) (this._minute + b3);
            this._minute = b4;
            byte b5 = (byte) (this._hour + b2);
            this._hour = b5;
            if (b4 > 59) {
                this._minute = (byte) (b4 + CBORConstants.BYTE_TAG_DECIMAL_FRACTION);
                this._hour = (byte) (b5 + 1);
            }
            byte b6 = this._hour;
            if (b6 < 24) {
                return;
            }
            this._hour = (byte) (b6 - Ascii.CAN);
            byte b7 = (byte) (this._day + 1);
            this._day = b7;
            if (b7 <= last_day_in_month(this._year, this._month)) {
                return;
            }
            this._day = (byte) 1;
            byte b8 = (byte) (this._month + 1);
            this._month = b8;
            if (b8 <= 12) {
                return;
            }
            this._month = (byte) (b8 - 12);
            short s2 = (short) (this._year + 1);
            this._year = s2;
            if (s2 > 9999) {
                throw new IllegalArgumentException("year exceeds 9999");
            }
            return;
        }
        byte b9 = (byte) (this._minute + b3);
        this._minute = b9;
        byte b10 = (byte) (this._hour + b2);
        this._hour = b10;
        if (b9 < 0) {
            this._minute = (byte) (b9 + 60);
            this._hour = (byte) (b10 - 1);
        }
        byte b11 = this._hour;
        if (b11 >= 0) {
            return;
        }
        this._hour = (byte) (b11 + Ascii.CAN);
        byte b12 = (byte) (this._day - 1);
        this._day = b12;
        if (b12 >= 1) {
            return;
        }
        byte b13 = (byte) (this._month - 1);
        this._month = b13;
        if (b13 >= 1) {
            this._day = (byte) (b12 + last_day_in_month(this._year, b13));
            return;
        }
        byte b14 = (byte) (b13 + 12);
        this._month = b14;
        short s3 = (short) (this._year - 1);
        this._year = s3;
        if (s3 < 1) {
            throw new IllegalArgumentException("year is less than 1");
        }
        this._day = (byte) (b12 + last_day_in_month(s3, b14));
    }

    private static byte checkAndCastDay(int i2, int i3, int i4) {
        byte bLast_day_in_month = last_day_in_month(i3, i4);
        if (i2 < 1 || i2 > bLast_day_in_month) {
            throw new IllegalArgumentException(BackEventCompat$$ExternalSyntheticOutline3.m(i4, bLast_day_in_month, " must be between 1 and ", " inclusive", Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Day ", i2, " for year ", i3, " and month ")));
        }
        return (byte) i2;
    }

    private static byte checkAndCastHour(int i2) {
        if (i2 < 0 || i2 > 23) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Hour ", " must be between 0 and 23 inclusive"));
        }
        return (byte) i2;
    }

    private static byte checkAndCastMinute(int i2) {
        if (i2 < 0 || i2 > 59) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Minute ", " must be between between 0 and 59 inclusive"));
        }
        return (byte) i2;
    }

    private static byte checkAndCastMonth(int i2) {
        if (i2 < 1 || i2 > 12) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Month ", " must be between 1 and 12 inclusive"));
        }
        return (byte) i2;
    }

    private static byte checkAndCastSecond(int i2) {
        if (i2 < 0 || i2 > 59) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Second ", " must be between between 0 and 59 inclusive"));
        }
        return (byte) i2;
    }

    private static short checkAndCastYear(int i2) {
        if (i2 < 1 || i2 > 9999) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Year ", " must be between 1 and 9999 inclusive"));
        }
        return (short) i2;
    }

    private static Precision checkFraction(Precision precision, BigDecimal bigDecimal) {
        if (precision.includes(Precision.SECOND)) {
            if (bigDecimal != null && (bigDecimal.signum() == -1 || BigDecimal.ONE.compareTo(bigDecimal) != 1)) {
                throw new IllegalArgumentException(String.format("Fractional seconds %s must be greater than or equal to 0 and less than 1", bigDecimal));
            }
        } else if (bigDecimal != null) {
            throw new IllegalArgumentException("Fraction must be null for non-second precision: " + bigDecimal);
        }
        return precision;
    }

    private void clearUnusedPrecision() {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[this._precision.ordinal()];
        if (i2 != 3) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        return;
                    } else {
                        this._month = (byte) 1;
                    }
                }
                this._day = (byte) 1;
            }
            this._hour = (byte) 0;
            this._minute = (byte) 0;
        }
        this._second = (byte) 0;
        this._fraction = null;
    }

    @Deprecated
    public static Timestamp createFromUtcFields(Precision precision, int i2, int i3, int i4, int i5, int i6, int i7, BigDecimal bigDecimal, Integer num) {
        return new Timestamp(precision, i2, i3, i4, i5, i6, i7, bigDecimal, num, false, true);
    }

    private static IllegalArgumentException fail(CharSequence charSequence) {
        return new IllegalArgumentException("invalid timestamp: " + ((Object) IonTextUtils.printString(charSequence)));
    }

    private static IllegalArgumentException fail(CharSequence charSequence, String str) {
        return new IllegalArgumentException("invalid timestamp: " + str + ": " + ((Object) IonTextUtils.printString(charSequence)));
    }

    private BigDecimal fastRoundZeroFloor(BigDecimal bigDecimal) {
        return isIntegralZero(bigDecimal) ? bigDecimal.signum() < 0 ? BigDecimal.ONE.negate() : BigDecimal.ZERO : bigDecimal.setScale(0, RoundingMode.FLOOR);
    }

    public static Timestamp forCalendar(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return new Timestamp(calendar);
    }

    public static Timestamp forDateZ(Date date) {
        if (date == null) {
            return null;
        }
        return new Timestamp(date.getTime(), UTC_OFFSET);
    }

    public static Timestamp forDay(int i2, int i3, int i4) {
        return new Timestamp(i2, i3, i4);
    }

    public static Timestamp forEpochSecond(long j2, int i2, Integer num) {
        Timestamp timestampForMillis = forMillis(j2 * 1000, num);
        if (i2 == 0) {
            return timestampForMillis;
        }
        if (i2 < 0 || i2 > 999999999) {
            throw new IllegalArgumentException("nanoOffset must be between 0 and 999,999,999");
        }
        timestampForMillis._fraction = timestampForMillis._fraction.add(BigDecimal.valueOf(i2).movePointLeft(9));
        return timestampForMillis;
    }

    public static Timestamp forMillis(long j2, Integer num) {
        return new Timestamp(j2, num);
    }

    public static Timestamp forMillis(BigDecimal bigDecimal, Integer num) {
        return new Timestamp(bigDecimal, num);
    }

    public static Timestamp forMinute(int i2, int i3, int i4, int i5, int i6, Integer num) {
        return new Timestamp(i2, i3, i4, i5, i6, num);
    }

    public static Timestamp forMonth(int i2, int i3) {
        return new Timestamp(i2, i3);
    }

    public static Timestamp forSecond(int i2, int i3, int i4, int i5, int i6, int i7, Integer num) {
        return new Timestamp(i2, i3, i4, i5, i6, i7, num);
    }

    public static Timestamp forSecond(int i2, int i3, int i4, int i5, int i6, BigDecimal bigDecimal, Integer num) {
        int iIntValue = bigDecimal.intValue();
        return new Timestamp(Precision.SECOND, i2, i3, i4, i5, i6, iIntValue, bigDecimal.subtract(BigDecimal.valueOf(iIntValue)), num, true, true);
    }

    public static Timestamp forSqlTimestampZ(java.sql.Timestamp timestamp) {
        if (timestamp == null) {
            return null;
        }
        Timestamp timestamp2 = new Timestamp(timestamp.getTime(), UTC_OFFSET);
        timestamp2._fraction = BigDecimal.valueOf(timestamp.getNanos()).movePointLeft(9);
        return timestamp2;
    }

    public static Timestamp forYear(int i2) {
        return new Timestamp(i2);
    }

    private boolean isIntegralZero(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 || bigDecimal.scale() < -63 || bigDecimal.precision() - bigDecimal.scale() <= 0;
    }

    private static boolean isValidFollowChar(char c2) {
        if (c2 == '\t' || c2 == '\n' || c2 == '\r' || c2 == '\"' || c2 == ',' || c2 == '{' || c2 == '}') {
            return true;
        }
        switch (c2) {
            case '\'':
            case '(':
            case ')':
                return true;
            default:
                switch (c2) {
                    case '[':
                    case '\\':
                    case ']':
                        return true;
                    default:
                        return false;
                }
        }
    }

    private static byte last_day_in_month(int i2, int i3) {
        return (byte) ((i2 % 4 != 0 || (i2 % 100 == 0 && i2 % 400 != 0)) ? NORMAL_DAYS_IN_MONTH[i3] : LEAP_DAYS_IN_MONTH[i3]);
    }

    private Timestamp make_localtime() {
        Integer num = this._offset;
        int iIntValue = num != null ? num.intValue() : 0;
        Timestamp timestamp = new Timestamp(this._precision, this._year, this._month, this._day, this._hour, this._minute, this._second, this._fraction, this._offset, false, false);
        timestamp.apply_offset(-iIntValue);
        return timestamp;
    }

    public static Timestamp now() {
        return new Timestamp(System.currentTimeMillis(), UNKNOWN_OFFSET);
    }

    public static Timestamp nowZ() {
        return new Timestamp(System.currentTimeMillis(), UTC_OFFSET);
    }

    private void print(Appendable appendable, int i2) throws IOException {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        print(appendable, this, i2);
    }

    private static void print(Appendable appendable, Timestamp timestamp, int i2) throws IOException {
        if (timestamp == null) {
            appendable.append(NULL_TIMESTAMP_IMAGE);
            return;
        }
        Precision precision = timestamp._precision;
        Precision precision2 = Precision.SECOND;
        if (precision == precision2 && timestamp._fraction != null) {
            requirePrecisionWithinLimit(timestamp, i2);
        }
        print_digits(appendable, timestamp._year, 4);
        if (timestamp._precision == Precision.YEAR) {
            appendable.append(ExifInterface.GPS_DIRECTION_TRUE);
            return;
        }
        appendable.append("-");
        print_digits(appendable, timestamp._month, 2);
        if (timestamp._precision == Precision.MONTH) {
            appendable.append(ExifInterface.GPS_DIRECTION_TRUE);
            return;
        }
        appendable.append("-");
        print_digits(appendable, timestamp._day, 2);
        if (timestamp._precision == Precision.DAY) {
            return;
        }
        appendable.append(ExifInterface.GPS_DIRECTION_TRUE);
        print_digits(appendable, timestamp._hour, 2);
        appendable.append(":");
        print_digits(appendable, timestamp._minute, 2);
        if (timestamp._precision == precision2) {
            appendable.append(":");
            print_digits(appendable, timestamp._second, 2);
            BigDecimal bigDecimal = timestamp._fraction;
            if (bigDecimal != null) {
                print_fractional_digits(appendable, bigDecimal);
            }
        }
        Integer num = timestamp._offset;
        if (num == null) {
            appendable.append("-00:00");
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            appendable.append(Matrix.MATRIX_TYPE_ZERO);
            return;
        }
        if (iIntValue < 0) {
            iIntValue = -iIntValue;
            appendable.append('-');
        } else {
            appendable.append('+');
        }
        int i3 = iIntValue / 60;
        print_digits(appendable, i3, 2);
        appendable.append(":");
        print_digits(appendable, iIntValue - (i3 * 60), 2);
    }

    private static void print_digits(Appendable appendable, int i2, int i3) throws IOException {
        char[] cArr = new char[i3];
        int i4 = i3;
        while (i4 > 0) {
            i4--;
            int i5 = i2 / 10;
            cArr[i4] = (char) ((i2 - (i5 * 10)) + 48);
            i2 = i5;
        }
        while (i4 > 0) {
            i4--;
            cArr[i4] = '0';
        }
        for (int i6 = 0; i6 < i3; i6++) {
            appendable.append(cArr[i6]);
        }
    }

    private static void print_fractional_digits(Appendable appendable, BigDecimal bigDecimal) throws IOException {
        String plainString = bigDecimal.toPlainString();
        if (plainString.charAt(0) == '0') {
            plainString = plainString.substring(1);
        }
        appendable.append(plainString);
    }

    private static int read_digits(CharSequence charSequence, int i2, int i3, int i4, String str) {
        int i5 = i2 + i3;
        if (charSequence.length() < i5) {
            throw fail(charSequence, NativeModuleInitializer$$ExternalSyntheticLambda54.m(i3, str, " requires ", " digits"));
        }
        int i6 = 0;
        while (i2 < i5) {
            char cCharAt = charSequence.charAt(i2);
            if (!Character.isDigit(cCharAt)) {
                StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, " has non-digit character ");
                sbM.append(IonTextUtils.printCodePointAsString(cCharAt));
                throw fail(charSequence, sbM.toString());
            }
            i6 = (i6 * 10) + (cCharAt - '0');
            i2++;
        }
        if (i4 != -1) {
            if (i2 >= charSequence.length() || charSequence.charAt(i2) != i4) {
                StringBuilder sbM2 = C0742g$$ExternalSyntheticOutline0.m(str, " should end with ");
                sbM2.append(IonTextUtils.printCodePointAsString(i4));
                throw fail(charSequence, sbM2.toString());
            }
        } else if (i2 < charSequence.length() && Character.isDigit(charSequence.charAt(i2))) {
            throw fail(charSequence, NativeModuleInitializer$$ExternalSyntheticLambda54.m(i3, str, " requires ", " digits but has more"));
        }
        return i6;
    }

    private static byte requireByte(int i2, String str) {
        if (i2 > 127 || i2 < -128) {
            throw new IllegalArgumentException(String.format("%s of %d is out of range.", str, Integer.valueOf(i2)));
        }
        return (byte) i2;
    }

    private static void requirePrecisionWithinLimit(Timestamp timestamp, int i2) {
        if (timestamp._fraction.scale() > i2) {
            throw new IonException(String.format("Timestamp with %d digits of precision cannot be serialized because it exceeds the configurable maximum timestamp precision of %d digits. Timestamps that require more digits may be written using a text writer configured with IonTextWriterBuilder.withMaximumTimestampPrecisionDigits.", Integer.valueOf(timestamp._fraction.scale()), Integer.valueOf(i2)));
        }
    }

    private static short requireShort(int i2, String str) {
        if (i2 > 32767 || i2 < -32768) {
            throw new IllegalArgumentException(String.format("%s of %d is out of range.", str, Integer.valueOf(i2)));
        }
        return (short) i2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0018. Please report as an issue. */
    private void set_fields_from_calendar(Calendar calendar, Precision precision, boolean z2) {
        boolean z3;
        int i2;
        this._precision = precision;
        Integer num = UNKNOWN_OFFSET;
        this._offset = num;
        boolean zIsSet = calendar.isSet(14);
        boolean z4 = false;
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[this._precision.ordinal()]) {
            case 1:
            case 2:
                this._second = checkAndCastSecond(calendar.get(13));
                if (zIsSet) {
                    BigDecimal bigDecimalMovePointLeft = BigDecimal.valueOf(calendar.get(14)).movePointLeft(3);
                    this._fraction = bigDecimalMovePointLeft;
                    checkFraction(precision, bigDecimalMovePointLeft);
                    break;
                }
            case 3:
                this._hour = checkAndCastHour(calendar.get(11));
                this._minute = checkAndCastMinute(calendar.get(12));
                if (z2 && calendar.isSet(15)) {
                    int i3 = calendar.get(15);
                    if (calendar.isSet(16)) {
                        i3 += calendar.get(16);
                    }
                    this._offset = Integer.valueOf(i3 / 60000);
                    break;
                }
            case 4:
                z3 = true;
                this._month = checkAndCastMonth(calendar.get(2) + 1);
                if (calendar.get(0) == 1) {
                    i2 = calendar.get(1);
                } else {
                    i2 = -calendar.get(1);
                }
                this._year = checkAndCastYear(i2);
                z4 = z3;
                break;
            case 5:
                z3 = false;
                this._month = checkAndCastMonth(calendar.get(2) + 1);
                if (calendar.get(0) == 1) {
                    i2 = calendar.get(1);
                } else {
                    i2 = -calendar.get(1);
                }
                this._year = checkAndCastYear(i2);
                z4 = z3;
                break;
            case 6:
                z3 = false;
                if (calendar.get(0) == 1) {
                    i2 = calendar.get(1);
                } else {
                    i2 = -calendar.get(1);
                }
                this._year = checkAndCastYear(i2);
                z4 = z3;
                break;
        }
        if (z4) {
            this._day = checkAndCastDay(calendar.get(5), this._year, this._month);
        }
        Integer num2 = this._offset;
        if (num2 != num) {
            apply_offset(num2.intValue());
        }
    }

    private void set_fields_from_millis(long j2) {
        if (j2 < MINIMUM_TIMESTAMP_IN_MILLIS) {
            throw new IllegalArgumentException("year is less than 1");
        }
        Date date = new Date(j2);
        this._minute = requireByte(date.getMinutes(), "Minute");
        this._second = requireByte(date.getSeconds(), "Second");
        this._hour = requireByte(date.getHours(), "Hour");
        this._day = requireByte(date.getDate(), "Day");
        this._month = requireByte(date.getMonth() + 1, "Month");
        int i2 = -date.getTimezoneOffset();
        if (i2 >= 0 || MINIMUM_TIMESTAMP_IN_MILLIS - ((long) i2) <= j2) {
            this._year = requireShort(date.getYear() + 1900, "Year");
        } else {
            this._year = (short) 0;
        }
        apply_offset(i2);
        this._year = checkAndCastYear(this._year);
        byte bCheckAndCastMonth = checkAndCastMonth(this._month);
        this._month = bCheckAndCastMonth;
        this._day = checkAndCastDay(this._day, this._year, bCheckAndCastMonth);
        this._hour = checkAndCastHour(this._hour);
        this._minute = checkAndCastMinute(this._minute);
        this._second = checkAndCastSecond(this._second);
    }

    private static void throwTimestampOutOfRangeError(Number number) {
        throw new IllegalArgumentException("millis: " + number + " is outside of valid the range: from -62135769600000 (0001T), inclusive, to 253402300800000 (10000T) , exclusive");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    public static Timestamp valueOf(CharSequence charSequence) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Precision precision;
        int i7;
        int i8;
        BigDecimal bigDecimal;
        int i9;
        Integer numValueOf;
        int length = charSequence.length();
        if (length == 0) {
            throw fail(charSequence);
        }
        int i10 = 0;
        if (charSequence.charAt(0) == 'n') {
            int i11 = LEN_OF_NULL_IMAGE;
            if (length < i11 || !NULL_TIMESTAMP_IMAGE.contentEquals(charSequence.subSequence(0, i11))) {
                throw fail(charSequence);
            }
            if (length <= i11 || isValidFollowChar(charSequence.charAt(i11))) {
                return null;
            }
            throw fail(charSequence);
        }
        if (length < 5) {
            throw fail(charSequence, "year is too short (must be at least yyyyT)");
        }
        Precision precision2 = Precision.YEAR;
        int i12 = read_digits(charSequence, 0, 4, -1, "year");
        char cCharAt = charSequence.charAt(4);
        if (cCharAt == 'T') {
            i7 = 0;
            i8 = 0;
            i2 = 0;
            precision = precision2;
            bigDecimal = null;
            i4 = 4;
            i6 = 1;
            i3 = 1;
            i5 = 1;
        } else {
            if (cCharAt != '-') {
                throw fail(charSequence, "expected \"-\" between year and month, found " + IonTextUtils.printCodePointAsString(cCharAt));
            }
            if (length < 8) {
                throw fail(charSequence, "month is too short (must be yyyy-mmT)");
            }
            Precision precision3 = Precision.MONTH;
            i2 = 0;
            i3 = read_digits(charSequence, 5, 2, -1, "month");
            i4 = 7;
            i5 = 1;
            char cCharAt2 = charSequence.charAt(7);
            if (cCharAt2 == 'T') {
                precision = precision3;
                i10 = 0;
                i7 = 0;
                i8 = 0;
                i6 = 1;
            } else {
                if (cCharAt2 != '-') {
                    throw fail(charSequence, "expected \"-\" between month and day, found " + IonTextUtils.printCodePointAsString(cCharAt2));
                }
                if (length < 10) {
                    throw fail(charSequence, "too short for yyyy-mm-dd");
                }
                Precision precision4 = Precision.DAY;
                i6 = read_digits(charSequence, 8, 2, -1, FeedbackDaoConstants.COL_OPERATING_HOURS_DAY);
                if (length != 10) {
                    char cCharAt3 = charSequence.charAt(10);
                    if (cCharAt3 != 'T') {
                        throw fail(charSequence, "expected \"T\" after day, found " + IonTextUtils.printCodePointAsString(cCharAt3));
                    }
                    if (length == 11) {
                        precision = precision4;
                        i4 = 10;
                        i7 = 0;
                        i8 = 0;
                        bigDecimal = null;
                        i3 = i3;
                        i10 = 0;
                    } else {
                        i4 = 16;
                        if (length < 16) {
                            throw fail(charSequence, "too short for yyyy-mm-ddThh:mm");
                        }
                        int i13 = read_digits(charSequence, 11, 2, 58, "hour");
                        int i14 = read_digits(charSequence, 14, 2, -1, "minutes");
                        Precision precision5 = Precision.MINUTE;
                        if (length <= 16 || charSequence.charAt(16) != ':') {
                            i3 = i3;
                            i10 = i14;
                            precision = precision5;
                            bigDecimal = null;
                            i8 = i13;
                            i7 = 0;
                        } else {
                            i4 = 19;
                            if (length < 19) {
                                throw fail(charSequence, "too short for yyyy-mm-ddThh:mm:ss");
                            }
                            int i15 = read_digits(charSequence, 17, 2, -1, "seconds");
                            Precision precision6 = Precision.SECOND;
                            if (length <= 19 || charSequence.charAt(19) != '.') {
                                i10 = i14;
                                precision = precision6;
                                i8 = i13;
                                i7 = 0;
                                i2 = i15;
                            } else {
                                int i16 = 20;
                                while (length > i16 && Character.isDigit(charSequence.charAt(i16))) {
                                    i16++;
                                }
                                if (i16 <= 20) {
                                    throw fail(charSequence, "must have at least one digit after decimal point");
                                }
                                bigDecimal = new BigDecimal(charSequence.subSequence(19, i16).toString());
                                i3 = i3;
                                i10 = i14;
                                precision = precision6;
                                i8 = i13;
                                i7 = 0;
                                i2 = i15;
                                i4 = i16;
                            }
                        }
                    }
                } else {
                    precision = precision4;
                    i4 = 10;
                    i7 = 0;
                    i8 = 0;
                    bigDecimal = null;
                    i3 = i3;
                    i10 = 0;
                }
            }
            bigDecimal = null;
        }
        char cCharAt4 = i4 < length ? charSequence.charAt(i4) : '\n';
        int i17 = i7;
        if (cCharAt4 == 'Z') {
            i4++;
            int i18 = i5;
            numValueOf = Integer.valueOf(i17);
            i9 = i18;
        } else if (cCharAt4 != '+' && cCharAt4 != '-') {
            int i19 = AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[precision.ordinal()];
            if (i19 != 4 && i19 != 5 && i19 != 6) {
                throw fail(charSequence, "missing local offset");
            }
            i9 = i5;
            numValueOf = null;
        } else {
            if (length < i4 + 5) {
                throw fail(charSequence, "local offset too short");
            }
            int i20 = read_digits(charSequence, i4 + 1, 2, 58, "local offset hours");
            if (i20 < 0 || i20 > 23) {
                throw fail(charSequence, "local offset hours must be between 0 and 23 inclusive");
            }
            int i21 = read_digits(charSequence, i4 + 4, 2, -1, "local offset minutes");
            if (i21 > 59) {
                throw fail(charSequence, "local offset minutes must be between 0 and 59 inclusive");
            }
            i4 += 6;
            int i22 = (i20 * 60) + i21;
            if (cCharAt4 == '-') {
                i22 = -i22;
            }
            Integer numValueOf2 = (i22 == 0 && cCharAt4 == '-') ? null : Integer.valueOf(i22);
            i9 = i5;
            numValueOf = numValueOf2;
        }
        int i23 = i4 + i9;
        if (length <= i23 || isValidFollowChar(charSequence.charAt(i23))) {
            return new Timestamp(precision, i12, i3, i6, i8, i10, i2, bigDecimal, numValueOf, true, false);
        }
        throw fail(charSequence, "invalid excess characters");
    }

    public final Timestamp addDay(int i2) {
        return addMillisForPrecision(((long) i2) * 86400000, Precision.DAY, false);
    }

    public final Timestamp addHour(int i2) {
        return addMillisForPrecision(((long) i2) * 3600000, Precision.MINUTE, false);
    }

    public final Timestamp addMillis(long j2) {
        BigDecimal bigDecimal;
        return (j2 != 0 || !this._precision.includes(Precision.SECOND) || (bigDecimal = this._fraction) == null || bigDecimal.scale() < 3) ? addMillisForPrecision(j2, Precision.SECOND, true) : this;
    }

    public final Timestamp addMinute(int i2) {
        return addMillisForPrecision(((long) i2) * 60000, Precision.MINUTE, false);
    }

    public final Timestamp addMonth(int i2) {
        if (i2 == 0 && this._precision.includes(Precision.MONTH)) {
            return this;
        }
        Precision precision = this._precision;
        Precision precision2 = Precision.MONTH;
        if (precision.includes(precision2)) {
            precision2 = this._precision;
        }
        return addMonthForPrecision(i2, precision2);
    }

    public final Timestamp addSecond(int i2) {
        return addMillisForPrecision(((long) i2) * 1000, Precision.SECOND, false);
    }

    public final Timestamp addYear(int i2) {
        if (i2 == 0) {
            return this;
        }
        Calendar calendarCalendarValue = calendarValue();
        calendarCalendarValue.add(1, i2);
        return new Timestamp(calendarCalendarValue, this._precision, this._fraction, this._offset);
    }

    public final Timestamp adjustDay(int i2) {
        return adjustMillis(((long) i2) * 86400000);
    }

    public final Timestamp adjustHour(int i2) {
        return adjustMillis(((long) i2) * 3600000);
    }

    public final Timestamp adjustMillis(long j2) {
        if (j2 == 0) {
            return this;
        }
        Timestamp timestampAddMillisForPrecision = addMillisForPrecision(j2, this._precision, false);
        timestampAddMillisForPrecision.clearUnusedPrecision();
        if (timestampAddMillisForPrecision._precision.includes(Precision.SECOND)) {
            if (this._fraction == null) {
                timestampAddMillisForPrecision._fraction = null;
                return timestampAddMillisForPrecision;
            }
            if (timestampAddMillisForPrecision._fraction.scale() > this._fraction.scale()) {
                timestampAddMillisForPrecision._fraction = timestampAddMillisForPrecision._fraction.setScale(this._fraction.scale(), RoundingMode.FLOOR);
            }
        }
        return timestampAddMillisForPrecision;
    }

    public final Timestamp adjustMinute(int i2) {
        return adjustMillis(((long) i2) * 60000);
    }

    public final Timestamp adjustMonth(int i2) {
        return i2 == 0 ? this : addMonthForPrecision(i2, this._precision);
    }

    public final Timestamp adjustSecond(int i2) {
        return adjustMillis(((long) i2) * 1000);
    }

    public final Timestamp adjustYear(int i2) {
        return addYear(i2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    public Calendar calendarValue() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(_Private_Utils.UTC);
        long millis = getMillis();
        Integer num = this._offset;
        if (num == null || num.intValue() == 0) {
            gregorianCalendar.setTimeInMillis(millis);
        } else {
            int iIntValue = num.intValue() * 60000;
            gregorianCalendar.setTimeInMillis(millis + ((long) iIntValue));
            gregorianCalendar.set(15, iIntValue);
        }
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[this._precision.ordinal()];
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 == 6) {
                            gregorianCalendar.clear(2);
                        }
                    }
                    gregorianCalendar.clear(5);
                }
                gregorianCalendar.clear(11);
                gregorianCalendar.clear(12);
            }
            gregorianCalendar.clear(13);
            gregorianCalendar.clear(14);
            if (this._fraction == null) {
                gregorianCalendar.clear(14);
            }
        } else if (this._fraction == null) {
            gregorianCalendar.clear(14);
        }
        return gregorianCalendar;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Timestamp m12242clone() {
        return new Timestamp(this._precision, this._year, this._month, this._day, this._hour, this._minute, this._second, this._fraction, this._offset, false, false);
    }

    @Override // java.lang.Comparable
    public int compareTo(Timestamp timestamp) {
        long millis = getMillis();
        long millis2 = timestamp.getMillis();
        if (millis != millis2) {
            return millis < millis2 ? -1 : 1;
        }
        BigDecimal bigDecimal = this._fraction;
        if (bigDecimal == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        BigDecimal bigDecimal2 = timestamp._fraction;
        if (bigDecimal2 == null) {
            bigDecimal2 = BigDecimal.ZERO;
        }
        return bigDecimal.compareTo(bigDecimal2);
    }

    public Date dateValue() {
        return new Date(getMillis());
    }

    public boolean equals(Timestamp timestamp) {
        if (this == timestamp) {
            return true;
        }
        if (timestamp == null) {
            return false;
        }
        Precision precision = this._precision;
        Precision precision2 = Precision.SECOND;
        Precision precision3 = precision.includes(precision2) ? precision2 : this._precision;
        if (!timestamp._precision.includes(precision2)) {
            precision2 = timestamp._precision;
        }
        if (precision3 != precision2) {
            return false;
        }
        Integer num = this._offset;
        if (num == null) {
            if (timestamp._offset != null) {
                return false;
            }
        } else if (timestamp._offset == null) {
            return false;
        }
        if (this._year != timestamp._year || this._month != timestamp._month || this._day != timestamp._day || this._hour != timestamp._hour || this._minute != timestamp._minute || this._second != timestamp._second) {
            return false;
        }
        if (num != null && num.intValue() != timestamp._offset.intValue()) {
            return false;
        }
        BigDecimal bigDecimal = this._fraction;
        if ((bigDecimal != null && timestamp._fraction == null) || (bigDecimal == null && timestamp._fraction != null)) {
            return false;
        }
        if (bigDecimal == null && timestamp._fraction == null) {
            return true;
        }
        return bigDecimal.equals(timestamp._fraction);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Timestamp) {
            return equals((Timestamp) obj);
        }
        return false;
    }

    public int getDay() {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        return this._day;
    }

    public BigDecimal getDecimalMillis() {
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[this._precision.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(Date.UTC(this._year - 1900, this._month - 1, this._day, this._hour, this._minute, this._second));
                BigDecimal bigDecimal = this._fraction;
                return bigDecimal != null ? bigDecimalValueOf.add(bigDecimal.movePointRight(3)) : bigDecimalValueOf;
            default:
                throw new IllegalArgumentException();
        }
    }

    public BigDecimal getDecimalSecond() {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(this._second);
        BigDecimal bigDecimal = this._fraction;
        return bigDecimal != null ? bigDecimalValueOf.add(bigDecimal) : bigDecimalValueOf;
    }

    @Deprecated
    public BigDecimal getFractionalSecond() {
        return this._fraction;
    }

    public int getHour() {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        return this._hour;
    }

    public Integer getLocalOffset() {
        return this._offset;
    }

    public long getMillis() {
        long jUTC = Date.UTC(this._year - 1900, this._month - 1, this._day, this._hour, this._minute, this._second);
        BigDecimal bigDecimal = this._fraction;
        if (bigDecimal == null) {
            return jUTC;
        }
        BigDecimal bigDecimalMovePointRight = bigDecimal.movePointRight(3);
        return jUTC + ((long) (isIntegralZero(bigDecimalMovePointRight) ? 0 : bigDecimalMovePointRight.intValue()));
    }

    public int getMinute() {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        return this._minute;
    }

    public int getMonth() {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        return this._month;
    }

    public Precision getPrecision() {
        return this._precision;
    }

    public int getSecond() {
        return this._second;
    }

    public int getYear() {
        Integer num = this._offset;
        if (num != null && num.intValue() != 0) {
            this = make_localtime();
        }
        return this._year;
    }

    public int getZDay() {
        return this._day;
    }

    public BigDecimal getZDecimalSecond() {
        return getDecimalSecond();
    }

    @Deprecated
    public BigDecimal getZFractionalSecond() {
        return this._fraction;
    }

    public int getZHour() {
        return this._hour;
    }

    public int getZMinute() {
        return this._minute;
    }

    public int getZMonth() {
        return this._month;
    }

    public int getZSecond() {
        return this._second;
    }

    public int getZYear() {
        return this._year;
    }

    public int hashCode() {
        int i2 = HASH_SIGNATURE * 8191;
        BigDecimal bigDecimal = this._fraction;
        int iHashCode = i2 + (bigDecimal != null ? bigDecimal.hashCode() : 0);
        int i3 = ((((((((((((iHashCode ^ ((iHashCode << 19) ^ (iHashCode >> 13))) * 8191) + this._year) * 8191) + this._month) * 8191) + this._day) * 8191) + this._hour) * 8191) + this._minute) * 8191) + this._second;
        int i4 = i3 ^ ((i3 << 19) ^ (i3 >> 13));
        Precision precision = this._precision;
        if (precision == Precision.FRACTION) {
            precision = Precision.SECOND;
        }
        int iHashCode2 = precision.toString().hashCode() + (i4 * 8191);
        int i5 = (((iHashCode2 << 19) ^ (iHashCode2 >> 13)) ^ iHashCode2) * 8191;
        Integer num = this._offset;
        int iHashCode3 = i5 + (num != null ? num.hashCode() : 0);
        return ((iHashCode3 << 19) ^ (iHashCode3 >> 13)) ^ iHashCode3;
    }

    public void print(Appendable appendable) throws IOException {
        print(appendable, 10000);
    }

    public void printZ(Appendable appendable) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[this._precision.ordinal()]) {
            case 1:
            case 2:
            case 3:
                Timestamp timestampM12242clone = m12242clone();
                timestampM12242clone._offset = UTC_OFFSET;
                timestampM12242clone.print(appendable);
                break;
            case 4:
            case 5:
            case 6:
                print(appendable);
                break;
        }
    }

    public String toString() {
        return toString(10000);
    }

    public String toString(int i2) {
        StringBuilder sb = new StringBuilder(32);
        try {
            print(sb, i2);
            return sb.toString();
        } catch (IOException e2) {
            throw new RuntimeException("Exception printing to StringBuilder", e2);
        }
    }

    public String toZString() {
        StringBuilder sb = new StringBuilder(32);
        try {
            printZ(sb);
            return sb.toString();
        } catch (IOException e2) {
            throw new RuntimeException("Exception printing to StringBuilder", e2);
        }
    }

    public Timestamp withLocalOffset(Integer num) {
        Precision precision = getPrecision();
        return (precision.alwaysUnknownOffset() || _Private_Utils.safeEquals(num, getLocalOffset())) ? this : createFromUtcFields(precision, getZYear(), getZMonth(), getZDay(), getZHour(), getZMinute(), getZSecond(), getZFractionalSecond(), num);
    }
}
