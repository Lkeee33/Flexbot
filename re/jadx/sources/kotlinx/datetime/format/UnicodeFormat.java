package kotlinx.datetime.format;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import io.ktor.util.date.GMTDateParser;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface UnicodeFormat {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Companion;", "", "<init>", "()V", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive;", "Lkotlinx/datetime/format/UnicodeFormat;", "<init>", "()V", "DateBased", "OffsetBased", "TimeBased", "ZoneBased", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "Lkotlinx/datetime/format/UnknownUnicodeDirective;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class Directive implements UnicodeFormat {

        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0013\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0013\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()¨\u0006*"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "CyclicYearName", "DayOfMonth", "DayOfWeek", "DayOfWeekInMonth", "DayOfYear", "Era", "LocalizedDayOfWeek", "ModifiedJulianDay", "MonthOfYear", "QuarterOfYear", "RelatedGregorianYear", "StandaloneLocalizedDayOfWeek", "StandaloneMonthOfYear", "StandaloneQuarterOfYear", "WeekBasedYear", "WeekOfMonth", "WeekOfWeekBasedYear", "Year", "YearOfEra", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$CyclicYearName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeekInMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Era;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$ModifiedJulianDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$MonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$QuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$RelatedGregorianYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Year;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$YearOfEra;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static abstract class DateBased extends Directive {

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class CyclicYearName extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public CyclicYearName(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = Matrix.MATRIX_TYPE_RANDOM_UT;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("cyclic-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class DayOfMonth extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public DayOfMonth(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.DAY_OF_MONTH;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.dayOfMonth(Padding.NONE);
                    } else if (i2 == 2) {
                        builder.dayOfMonth(Padding.ZERO);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class DayOfWeek extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public DayOfWeek(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'E';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class DayOfWeekInMonth extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public DayOfWeekInMonth(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'F';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("day-of-week-in-month", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class DayOfYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public DayOfYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'D';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.dayOfYear(Padding.NONE);
                    } else if (i2 == 3) {
                        builder.dayOfYear(Padding.ZERO);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class Era extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public Era(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'G';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class LocalizedDayOfWeek extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public LocalizedDayOfWeek(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'e';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class ModifiedJulianDay extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public ModifiedJulianDay(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'g';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("modified-julian-day", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class MonthOfYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public MonthOfYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.MONTH;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.monthNumber(Padding.NONE);
                        return;
                    }
                    if (i2 == 2) {
                        builder.monthNumber(Padding.ZERO);
                    } else {
                        if (i2 == 3 || i2 == 4 || i2 == 5) {
                            UnicodeKt.localizedDirective$default(this, null, 1, null);
                            throw new KotlinNothingValueException();
                        }
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class QuarterOfYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public QuarterOfYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'Q';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1 || i2 == 2) {
                        UnicodeKt.unsupportedDirective$default("quarter-of-year", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 3 || i2 == 4 || i2 == 5) {
                        UnicodeKt.localizedDirective$default(this, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    UnicodeKt.unknownLength(this);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class RelatedGregorianYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public RelatedGregorianYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'r';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("related-gregorian-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class StandaloneLocalizedDayOfWeek extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public StandaloneLocalizedDayOfWeek(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'c';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class StandaloneMonthOfYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public StandaloneMonthOfYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = Matrix.MATRIX_TYPE_RANDOM_LT;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.monthNumber(Padding.NONE);
                        return;
                    }
                    if (i2 == 2) {
                        builder.monthNumber(Padding.ZERO);
                    } else {
                        if (i2 == 3 || i2 == 4 || i2 == 5) {
                            UnicodeKt.localizedDirective$default(this, null, 1, null);
                            throw new KotlinNothingValueException();
                        }
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class StandaloneQuarterOfYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public StandaloneQuarterOfYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'q';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1 || i2 == 2) {
                        UnicodeKt.unsupportedDirective$default("standalone-quarter-of-year", null, 2, null);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 3 || i2 == 4 || i2 == 5) {
                        UnicodeKt.localizedDirective$default(this, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    UnicodeKt.unknownLength(this);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class WeekBasedYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public WeekBasedYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.YEAR;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("week-based-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class WeekOfMonth extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public WeekOfMonth(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'W';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("week-of-month", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class WeekOfWeekBasedYear extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public WeekOfWeekBasedYear(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'w';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.unsupportedDirective$default("week-of-week-based-year", null, 2, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class Year extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public Year(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = AbstractJsonLexerKt.UNICODE_ESC;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.year(Padding.NONE);
                        return;
                    }
                    if (i2 == 2) {
                        builder.yearTwoDigits();
                        return;
                    }
                    if (i2 == 3) {
                        UnicodeKt.unsupportedPadding(this, i2);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 4) {
                        builder.year(Padding.ZERO);
                    } else {
                        UnicodeKt.unsupportedPadding(this, i2);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class YearOfEra extends DateBased {
                public final int formatLength;
                public final char formatLetter;

                public YearOfEra(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'y';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.DateBased
                public final void addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        LocalDateFormatKt.yearOfEra(builder, Padding.NONE);
                        return;
                    }
                    if (i2 == 2) {
                        LocalDateFormatKt.yearOfEraTwoDigits(builder, 2000);
                        return;
                    }
                    if (i2 == 3) {
                        UnicodeKt.unsupportedPadding(this, i2);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 4) {
                        LocalDateFormatKt.yearOfEra(builder, Padding.ZERO);
                    } else {
                        UnicodeKt.unsupportedPadding(this, i2);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            private DateBased() {
                super(0);
            }

            public /* synthetic */ DateBased(int i2) {
                this();
            }

            public abstract void addToFormat(DateTimeFormatBuilder.WithDate withDate);
        }

        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "LocalizedZoneOffset", "ZoneOffset1", "ZoneOffset2", "ZoneOffset3", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset1;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset2;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset3;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static abstract class OffsetBased extends Directive {

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class LocalizedZoneOffset extends OffsetBased {
                public final int formatLength;
                public final char formatLetter;

                public LocalizedZoneOffset(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'O';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final void addToFormat$1(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputMinutes() {
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputSeconds() {
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class ZoneOffset1 extends OffsetBased {
                public final int formatLength;
                public final char formatLetter;

                public ZoneOffset1(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'X';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final void addToFormat$1(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        offset(builder, true, false);
                        return;
                    }
                    if (i2 == 2) {
                        offset(builder, true, false);
                        return;
                    }
                    if (i2 == 3) {
                        offset(builder, true, true);
                        return;
                    }
                    if (i2 == 4) {
                        offset(builder, true, false);
                    } else if (i2 == 5) {
                        offset(builder, true, true);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputMinutes() {
                    return this.formatLength == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputSeconds() {
                    return this.formatLength <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class ZoneOffset2 extends OffsetBased {
                public final int formatLength;
                public final char formatLetter;

                public ZoneOffset2(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'x';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final void addToFormat$1(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        offset(builder, false, false);
                        return;
                    }
                    if (i2 == 2) {
                        offset(builder, false, false);
                        return;
                    }
                    if (i2 == 3) {
                        offset(builder, false, true);
                        return;
                    }
                    if (i2 == 4) {
                        offset(builder, false, false);
                    } else if (i2 == 5) {
                        offset(builder, false, true);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputMinutes() {
                    return this.formatLength == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputSeconds() {
                    return this.formatLength <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class ZoneOffset3 extends OffsetBased {
                public final int formatLength;
                public final char formatLetter;

                public ZoneOffset3(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = Matrix.MATRIX_TYPE_ZERO;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final void addToFormat$1(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        offset(builder, false, false);
                        return;
                    }
                    if (i2 == 4) {
                        LocalizedZoneOffset localizedZoneOffset = new LocalizedZoneOffset(4);
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.localizedDirective$default(localizedZoneOffset, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 5) {
                        offset(builder, false, true);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputMinutes() {
                    return WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.OffsetBased
                public final WhenToOutput outputSeconds() {
                    return this.formatLength <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            private OffsetBased() {
                super(0);
            }

            public /* synthetic */ OffsetBased(int i2) {
                this();
            }

            public abstract void addToFormat$1(DateTimeFormatBuilder.WithUtcOffset withUtcOffset);

            public final void offset(DateTimeFormatBuilder.WithUtcOffset withUtcOffset, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(withUtcOffset, "<this>");
                UtcOffsetFormatKt.isoOffset(withUtcOffset, z2, z3, outputMinutes(), outputSeconds());
            }

            public abstract WhenToOutput outputMinutes();

            public abstract WhenToOutput outputSeconds();
        }

        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "AmPmHourOfDay", "AmPmMarker", "HourOfDay", "MinuteOfHour", "WithSecondPrecision", "WithSubsecondPrecision", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmHourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmMarker;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$HourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$MinuteOfHour;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static abstract class TimeBased extends Directive {

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class AmPmHourOfDay extends TimeBased {
                public final int formatLength;
                public final char formatLetter;

                public AmPmHourOfDay(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.HOURS;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class AmPmMarker extends TimeBased {
                public final int formatLength;
                public final char formatLetter;

                public AmPmMarker(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'a';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class HourOfDay extends TimeBased {
                public final int formatLength;
                public final char formatLetter;

                public HourOfDay(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'H';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.hour(Padding.NONE);
                    } else if (i2 == 2) {
                        builder.hour(Padding.ZERO);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class MinuteOfHour extends TimeBased {
                public final int formatLength;
                public final char formatLetter;

                public MinuteOfHour(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.MINUTES;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    int i2 = this.formatLength;
                    if (i2 == 1) {
                        builder.minute(Padding.NONE);
                    } else if (i2 == 2) {
                        builder.minute(Padding.ZERO);
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "()V", "SecondOfMinute", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
            public static abstract class WithSecondPrecision extends TimeBased {

                /* JADX INFO: compiled from: Unicode.kt */
                public static final class SecondOfMinute extends WithSecondPrecision {
                    public final int formatLength;
                    public final char formatLetter;

                    public SecondOfMinute(int i2) {
                        super(0);
                        this.formatLength = i2;
                        this.formatLetter = GMTDateParser.SECONDS;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                    public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        int i2 = this.formatLength;
                        if (i2 == 1) {
                            builder.second(Padding.NONE);
                        } else if (i2 == 2) {
                            builder.second(Padding.ZERO);
                        } else {
                            UnicodeKt.unknownLength(this);
                            throw new KotlinNothingValueException();
                        }
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                private WithSecondPrecision() {
                    super(0);
                }

                public /* synthetic */ WithSecondPrecision(int i2) {
                    this();
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "()V", "FractionOfSecond", "MilliOfDay", "NanoOfDay", "NanoOfSecond", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
            public static abstract class WithSubsecondPrecision extends WithSecondPrecision {

                /* JADX INFO: compiled from: Unicode.kt */
                public static final class FractionOfSecond extends WithSubsecondPrecision {
                    public final int formatLength;
                    public final char formatLetter;

                    public FractionOfSecond(int i2) {
                        super(0);
                        this.formatLength = i2;
                        this.formatLetter = 'S';
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                    public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        builder.secondFraction(this.formatLength);
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                /* JADX INFO: compiled from: Unicode.kt */
                public static final class MilliOfDay extends WithSubsecondPrecision {
                    public final int formatLength;
                    public final char formatLetter;

                    public MilliOfDay(int i2) {
                        super(0);
                        this.formatLength = i2;
                        this.formatLetter = 'A';
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                    public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.unsupportedDirective$default("millisecond-of-day", null, 2, null);
                        throw new KotlinNothingValueException();
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                /* JADX INFO: compiled from: Unicode.kt */
                public static final class NanoOfDay extends WithSubsecondPrecision {
                    public final int formatLength;
                    public final char formatLetter;

                    public NanoOfDay(int i2) {
                        super(0);
                        this.formatLength = i2;
                        this.formatLetter = 'N';
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                    public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.unsupportedDirective$default("nanosecond-of-day", null, 2, null);
                        throw new KotlinNothingValueException();
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                /* JADX INFO: compiled from: Unicode.kt */
                public static final class NanoOfSecond extends WithSubsecondPrecision {
                    public final int formatLength;
                    public final char formatLetter;

                    public NanoOfSecond(int i2) {
                        super(0);
                        this.formatLength = i2;
                        this.formatLetter = 'n';
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive.TimeBased
                    public final void addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        UnicodeKt.unsupportedDirective("nano-of-second", "Maybe you meant 'S' instead of 'n'?");
                        throw new KotlinNothingValueException();
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                    public final char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                private WithSubsecondPrecision() {
                    super(0);
                }

                public /* synthetic */ WithSubsecondPrecision(int i2) {
                    this();
                }
            }

            private TimeBased() {
                super(0);
            }

            public /* synthetic */ TimeBased(int i2) {
                this();
            }

            public abstract void addToFormat(DateTimeFormatBuilder.WithTime withTime);
        }

        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "GenericTimeZoneName", "TimeZoneId", "TimeZoneName", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneId;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneName;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static abstract class ZoneBased extends Directive {

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class GenericTimeZoneName extends ZoneBased {
                public final int formatLength;
                public final char formatLetter;

                public GenericTimeZoneName(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'v';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.ZoneBased
                public final void addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective$default(this, null, 1, null);
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class TimeZoneId extends ZoneBased {
                public final int formatLength;
                public final char formatLetter;

                public TimeZoneId(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = 'V';
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.ZoneBased
                public final void addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    if (this.formatLength == 2) {
                        builder.timeZoneId();
                    } else {
                        UnicodeKt.unknownLength(this);
                        throw new KotlinNothingValueException();
                    }
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: compiled from: Unicode.kt */
            public static final class TimeZoneName extends ZoneBased {
                public final int formatLength;
                public final char formatLetter;

                public TimeZoneName(int i2) {
                    super(0);
                    this.formatLength = i2;
                    this.formatLetter = GMTDateParser.ZONE;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive.ZoneBased
                public final void addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    UnicodeKt.localizedDirective(this, "Format 'V' can be used to format time zone IDs in a locale-invariant manner.");
                    throw new KotlinNothingValueException();
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.UnicodeFormat.Directive
                public final char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            private ZoneBased() {
                super(0);
            }

            public /* synthetic */ ZoneBased(int i2) {
                this();
            }

            public abstract void addToFormat(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents);
        }

        private Directive() {
        }

        public /* synthetic */ Directive(int i2) {
            this();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Directive)) {
                return false;
            }
            Directive directive = (Directive) obj;
            return getFormatLetter() == directive.getFormatLetter() && getFormatLength() == directive.getFormatLength();
        }

        public abstract int getFormatLength();

        public abstract char getFormatLetter();

        public final int hashCode() {
            return getFormatLength() + (Character.hashCode(getFormatLetter()) * 31);
        }

        public final String toString() {
            return StringsKt__StringsJVMKt.repeat(String.valueOf(getFormatLetter()), getFormatLength());
        }
    }

    /* JADX INFO: compiled from: Unicode.kt */
    public static final class OptionalGroup implements UnicodeFormat {
        public final UnicodeFormat format;

        public OptionalGroup(UnicodeFormat format) {
            Intrinsics.checkNotNullParameter(format, "format");
            this.format = format;
        }

        public static OptionalGroup copy$default(OptionalGroup optionalGroup, UnicodeFormat format, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                format = optionalGroup.format;
            }
            optionalGroup.getClass();
            Intrinsics.checkNotNullParameter(format, "format");
            return new OptionalGroup(format);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OptionalGroup) && Intrinsics.areEqual(this.format, ((OptionalGroup) obj).format);
        }

        public final int hashCode() {
            return this.format.hashCode();
        }

        public final String toString() {
            return "[" + this.format + AbstractJsonLexerKt.END_LIST;
        }
    }

    /* JADX INFO: compiled from: Unicode.kt */
    public static final class Sequence implements UnicodeFormat {
        public final List<UnicodeFormat> formats;

        /* JADX WARN: Multi-variable type inference failed */
        public Sequence(List<? extends UnicodeFormat> formats) {
            Intrinsics.checkNotNullParameter(formats, "formats");
            this.formats = formats;
        }

        public static Sequence copy$default(Sequence sequence, List formats, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                formats = sequence.formats;
            }
            sequence.getClass();
            Intrinsics.checkNotNullParameter(formats, "formats");
            return new Sequence(formats);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Sequence) && Intrinsics.areEqual(this.formats, ((Sequence) obj).formats);
        }

        public final int hashCode() {
            return this.formats.hashCode();
        }

        public final String toString() {
            return CollectionsKt___CollectionsKt.joinToString$default(this.formats, "", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: compiled from: Unicode.kt */
    public static final class StringLiteral implements UnicodeFormat {
        public final String literal;

        public StringLiteral(String literal) {
            Intrinsics.checkNotNullParameter(literal, "literal");
            this.literal = literal;
        }

        public static StringLiteral copy$default(StringLiteral stringLiteral, String literal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                literal = stringLiteral.literal;
            }
            stringLiteral.getClass();
            Intrinsics.checkNotNullParameter(literal, "literal");
            return new StringLiteral(literal);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StringLiteral) && Intrinsics.areEqual(this.literal, ((StringLiteral) obj).literal);
        }

        public final int hashCode() {
            return this.literal.hashCode();
        }

        public final String toString() {
            String str = this.literal;
            if (Intrinsics.areEqual(str, "'")) {
                return "''";
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (Character.isLetter(str.charAt(i2))) {
                    return MinervaWrapper$$ExternalSyntheticLambda3.m("'", str, '\'');
                }
            }
            return str.length() == 0 ? "" : str;
        }
    }
}
