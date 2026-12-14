package kotlin.time;

import androidx.collection.SieveCacheKt;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import io.ktor.util.date.GMTDateParser;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes20.dex */
@JvmInline
public final class Duration implements Comparable<Duration> {
    public final long rawValue;
    public static final Companion Companion = new Companion(0);
    private static final long ZERO = m22777constructorimpl(0);
    private static final long INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
    private static final long NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);
    public static final long INVALID_RAW_VALUE = 9223372036854759646L;
    private static final long INVALID = m22777constructorimpl(INVALID_RAW_VALUE);

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001f\u0010\u0012\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0012\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u000e\u0010\u0014R\u001f\u0010\u0012\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u000e\u0010\u0017R\u001f\u0010\u001b\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u0019\u0010\u000fR\u001f\u0010\u001b\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014R\u001f\u0010\u001b\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\u001e\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001c\u0010\u000fR\u001f\u0010\u001e\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\u001f\u0010\u001e\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001c\u0010\u0017R\u001f\u0010!\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0011\u001a\u0004\b\u001f\u0010\u000fR\u001f\u0010!\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0015\u001a\u0004\b\u001f\u0010\u0014R\u001f\u0010!\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0018\u001a\u0004\b\u001f\u0010\u0017R\u001f\u0010$\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0011\u001a\u0004\b\"\u0010\u000fR\u001f\u0010$\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0015\u001a\u0004\b\"\u0010\u0014R\u001f\u0010$\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0018\u001a\u0004\b\"\u0010\u0017R\u001f\u0010'\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0011\u001a\u0004\b%\u0010\u000fR\u001f\u0010'\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0015\u001a\u0004\b%\u0010\u0014R\u001f\u0010'\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0018\u001a\u0004\b%\u0010\u0017R\u001f\u0010*\u001a\u00020\u0004*\u00020\r8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0011\u001a\u0004\b(\u0010\u000fR\u001f\u0010*\u001a\u00020\u0004*\u00020\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0015\u001a\u0004\b(\u0010\u0014R\u001f\u0010*\u001a\u00020\u0004*\u00020\u00168Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0018\u001a\u0004\b(\u0010\u0017R\u0014\u0010+\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010\u0006¨\u0006,"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "Lkotlin/time/Duration;", "ZERO", "J", "getZERO-UwyO8pc", "()J", "getZERO-UwyO8pc$annotations", "INVALID", "getINVALID-UwyO8pc$kotlin_stdlib", "getINVALID-UwyO8pc$kotlin_stdlib$annotations", "", "getNanoseconds-UwyO8pc", "(I)J", "getNanoseconds-UwyO8pc$annotations", "(I)V", "nanoseconds", "", "(J)J", "(J)V", "", "(D)J", "(D)V", "getMicroseconds-UwyO8pc", "getMicroseconds-UwyO8pc$annotations", "microseconds", "getMilliseconds-UwyO8pc", "getMilliseconds-UwyO8pc$annotations", "milliseconds", "getSeconds-UwyO8pc", "getSeconds-UwyO8pc$annotations", "seconds", "getMinutes-UwyO8pc", "getMinutes-UwyO8pc$annotations", "minutes", "getHours-UwyO8pc", "getHours-UwyO8pc$annotations", "hours", "getDays-UwyO8pc", "getDays-UwyO8pc$annotations", "days", "INVALID_RAW_VALUE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX INFO: renamed from: fromRawValue-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public static long m22822fromRawValueUwyO8pc$kotlin_stdlib(long j2) {
            long jM22777constructorimpl = Duration.m22777constructorimpl(j2);
            if (DurationJvmKt.getDurationAssertionsEnabled()) {
                if (Duration.m22801isInNanosimpl(jM22777constructorimpl)) {
                    long jM22797getValueimpl = Duration.m22797getValueimpl(jM22777constructorimpl);
                    if (-4611686018426999999L > jM22797getValueimpl || jM22797getValueimpl >= 4611686018427000000L) {
                        throw new AssertionError(Duration.m22797getValueimpl(jM22777constructorimpl) + " ns is out of nanoseconds range");
                    }
                } else {
                    long jM22797getValueimpl2 = Duration.m22797getValueimpl(jM22777constructorimpl);
                    if (-4611686018427387903L >= jM22797getValueimpl2 || jM22797getValueimpl2 >= 4611686018427387903L) {
                        long jM22797getValueimpl3 = Duration.m22797getValueimpl(jM22777constructorimpl);
                        if (jM22797getValueimpl3 != 4611686018427387903L && jM22797getValueimpl3 != -4611686018427387903L) {
                            throw new AssertionError(Duration.m22797getValueimpl(jM22777constructorimpl) + " ms is out of milliseconds range");
                        }
                    }
                    long jM22797getValueimpl4 = Duration.m22797getValueimpl(jM22777constructorimpl);
                    if (-4611686018426L <= jM22797getValueimpl4 && jM22797getValueimpl4 < 4611686018427L) {
                        throw new AssertionError(Duration.m22797getValueimpl(jM22777constructorimpl) + " ms is denormalized");
                    }
                }
            }
            return jM22777constructorimpl;
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22823getDaysUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22824getDaysUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22825getDaysUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22826getHoursUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22827getHoursUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22828getHoursUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getINVALID-UwyO8pc$kotlin_stdlib$annotations, reason: not valid java name */
        public static /* synthetic */ void m22829getINVALIDUwyO8pc$kotlin_stdlib$annotations() {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22830getMicrosecondsUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22831getMicrosecondsUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22832getMicrosecondsUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22833getMillisecondsUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22834getMillisecondsUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22835getMillisecondsUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22836getMinutesUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22837getMinutesUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22838getMinutesUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22839getNanosecondsUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22840getNanosecondsUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22841getNanosecondsUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22842getSecondsUwyO8pc$annotations(double d2) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22843getSecondsUwyO8pc$annotations(int i2) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22844getSecondsUwyO8pc$annotations(long j2) {
        }

        /* JADX INFO: renamed from: getZERO-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m22845getZEROUwyO8pc$annotations() {
        }
    }

    @Deprecated
    public /* synthetic */ Duration(long j2) {
        this.rawValue = j2;
    }

    /* JADX INFO: renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    private static final long m22773addValuesMixedRangesUwyO8pc(long j2, long j3, long j4) {
        long jNanosToMillis = DurationKt.nanosToMillis(j4);
        long jAddMillisWithoutOverflow = DurationKt.addMillisWithoutOverflow(j3, jNanosToMillis);
        if (-4611686018426L > jAddMillisWithoutOverflow || jAddMillisWithoutOverflow >= 4611686018427L) {
            return DurationKt.durationOfMillis(jAddMillisWithoutOverflow);
        }
        return DurationKt.durationOfNanos(DurationKt.millisToNanos(jAddMillisWithoutOverflow) + (j4 - DurationKt.millisToNanos(jNanosToMillis)));
    }

    /* JADX INFO: renamed from: appendFractional-impl, reason: not valid java name */
    private static final void m22774appendFractionalimpl(long j2, StringBuilder sb, int i2, int i3, int i4, String str, boolean z2) {
        sb.append(i2);
        if (i3 != 0) {
            sb.append('.');
            String strPadStart = StringsKt__StringsKt.padStart(String.valueOf(i3), i4, '0');
            int i5 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (z2 || i7 >= 3) {
                sb.append((CharSequence) strPadStart, 0, ((i5 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            } else {
                sb.append((CharSequence) strPadStart, 0, i7);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m22775boximpl(long j2) {
        return new Duration(j2);
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m22776compareToLRDsOJo(long j2, long j3) {
        long j4 = j2 ^ j3;
        if (j4 < 0 || (((int) j4) & 1) == 0) {
            return Intrinsics.compare(j2, j3);
        }
        int i2 = (((int) j2) & 1) - (((int) j3) & 1);
        return m22803isNegativeimpl(j2) ? -i2 : i2;
    }

    @Deprecated
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m22777constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m22778divLRDsOJo(long j2, long j3) {
        DurationUnit durationUnit = (DurationUnit) ComparisonsKt___ComparisonsJvmKt.maxOf(m22795getStorageUnitimpl(j2), m22795getStorageUnitimpl(j3));
        return m22813toDoubleimpl(j2, durationUnit) / m22813toDoubleimpl(j3, durationUnit);
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m22779divUwyO8pc(long j2, double d2) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(d2);
        if (iRoundToInt == d2 && iRoundToInt != 0) {
            return m22780divUwyO8pc(j2, iRoundToInt);
        }
        DurationUnit durationUnitM22795getStorageUnitimpl = m22795getStorageUnitimpl(j2);
        return DurationKt.toDuration(m22813toDoubleimpl(j2, durationUnitM22795getStorageUnitimpl) / d2, durationUnitM22795getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m22780divUwyO8pc(long j2, int i2) {
        if (i2 == 0) {
            if (m22804isPositiveimpl(j2)) {
                return INFINITE;
            }
            if (m22803isNegativeimpl(j2)) {
                return NEG_INFINITE;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (m22801isInNanosimpl(j2)) {
            return DurationKt.durationOfNanos(m22797getValueimpl(j2) / ((long) i2));
        }
        if (m22802isInfiniteimpl(j2)) {
            return m22808timesUwyO8pc(j2, MathKt__MathJVMKt.getSign(i2));
        }
        long j3 = i2;
        long jM22797getValueimpl = m22797getValueimpl(j2) / j3;
        if (-4611686018426L > jM22797getValueimpl || jM22797getValueimpl >= 4611686018427L) {
            return DurationKt.durationOfMillis(jM22797getValueimpl);
        }
        return DurationKt.durationOfNanos(DurationKt.millisToNanos(jM22797getValueimpl) + (DurationKt.millisToNanos(m22797getValueimpl(j2) - (jM22797getValueimpl * j3)) / j3));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m22781equalsimpl(long j2, Object obj) {
        return (obj instanceof Duration) && j2 == ((Duration) obj).rawValue;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m22782equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m22783getAbsoluteValueUwyO8pc(long j2) {
        return m22803isNegativeimpl(j2) ? m22821unaryMinusUwyO8pc(j2) : j2;
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    /* JADX INFO: renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m22784getHoursComponentimpl(long j2) {
        if (m22802isInfiniteimpl(j2)) {
            return 0;
        }
        return (int) (m22786getInWholeHoursimpl(j2) % ((long) 24));
    }

    /* JADX INFO: renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m22785getInWholeDaysimpl(long j2) {
        return m22816toLongimpl(j2, DurationUnit.DAYS);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m22786getInWholeHoursimpl(long j2) {
        return m22816toLongimpl(j2, DurationUnit.HOURS);
    }

    /* JADX INFO: renamed from: getInWholeMicroseconds-impl, reason: not valid java name */
    public static final long m22787getInWholeMicrosecondsimpl(long j2) {
        return m22816toLongimpl(j2, DurationUnit.MICROSECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m22788getInWholeMillisecondsimpl(long j2) {
        return (m22800isInMillisimpl(j2) && m22799isFiniteimpl(j2)) ? m22797getValueimpl(j2) : m22816toLongimpl(j2, DurationUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m22789getInWholeMinutesimpl(long j2) {
        return m22816toLongimpl(j2, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m22790getInWholeNanosecondsimpl(long j2) {
        long jM22797getValueimpl = m22797getValueimpl(j2);
        if (m22801isInNanosimpl(j2)) {
            return jM22797getValueimpl;
        }
        if (jM22797getValueimpl > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jM22797getValueimpl < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.millisToNanos(jM22797getValueimpl);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m22791getInWholeSecondsimpl(long j2) {
        return m22816toLongimpl(j2, DurationUnit.SECONDS);
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m22792getMinutesComponentimpl(long j2) {
        if (m22802isInfiniteimpl(j2)) {
            return 0;
        }
        return (int) (m22789getInWholeMinutesimpl(j2) % ((long) 60));
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m22793getNanosecondsComponentimpl(long j2) {
        if (m22802isInfiniteimpl(j2)) {
            return 0;
        }
        return (int) (m22800isInMillisimpl(j2) ? DurationKt.millisToNanos(m22797getValueimpl(j2) % ((long) 1000)) : m22797getValueimpl(j2) % ((long) 1000000000));
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m22794getSecondsComponentimpl(long j2) {
        if (m22802isInfiniteimpl(j2)) {
            return 0;
        }
        return (int) (m22791getInWholeSecondsimpl(j2) % ((long) 60));
    }

    /* JADX INFO: renamed from: getStorageUnit-impl, reason: not valid java name */
    private static final DurationUnit m22795getStorageUnitimpl(long j2) {
        return m22801isInNanosimpl(j2) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: getUnitDiscriminator-impl, reason: not valid java name */
    private static final int m22796getUnitDiscriminatorimpl(long j2) {
        return ((int) j2) & 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final long m22797getValueimpl(long j2) {
        return j2 >> 1;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m22798hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m22799isFiniteimpl(long j2) {
        return !m22802isInfiniteimpl(j2);
    }

    /* JADX INFO: renamed from: isInMillis-impl, reason: not valid java name */
    private static final boolean m22800isInMillisimpl(long j2) {
        return (((int) j2) & 1) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isInNanos-impl, reason: not valid java name */
    public static final boolean m22801isInNanosimpl(long j2) {
        return (((int) j2) & 1) == 0;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m22802isInfiniteimpl(long j2) {
        return j2 == INFINITE || j2 == NEG_INFINITE;
    }

    /* JADX INFO: renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m22803isNegativeimpl(long j2) {
        return j2 < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m22804isPositiveimpl(long j2) {
        return j2 > 0;
    }

    /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m22805minusLRDsOJo(long j2, long j3) {
        return m22806plusLRDsOJo(j2, m22821unaryMinusUwyO8pc(j3));
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m22806plusLRDsOJo(long j2, long j3) {
        if ((((int) j2) & 1) != (((int) j3) & 1)) {
            return m22800isInMillisimpl(j2) ? m22773addValuesMixedRangesUwyO8pc(j2, m22797getValueimpl(j2), m22797getValueimpl(j3)) : m22773addValuesMixedRangesUwyO8pc(j2, m22797getValueimpl(j3), m22797getValueimpl(j2));
        }
        if (m22801isInNanosimpl(j2)) {
            return DurationKt.durationOfNanosNormalized(m22797getValueimpl(j2) + m22797getValueimpl(j3));
        }
        long jAddMillisWithoutOverflow = DurationKt.addMillisWithoutOverflow(m22797getValueimpl(j2), m22797getValueimpl(j3));
        if (jAddMillisWithoutOverflow != INVALID_RAW_VALUE) {
            return (jAddMillisWithoutOverflow == 4611686018427387903L || jAddMillisWithoutOverflow == -4611686018427387903L) ? DurationKt.durationOfMillis(jAddMillisWithoutOverflow) : DurationKt.durationOfMillisNormalized(jAddMillisWithoutOverflow);
        }
        throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m22807timesUwyO8pc(long j2, double d2) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(d2);
        if (iRoundToInt == d2) {
            return m22808timesUwyO8pc(j2, iRoundToInt);
        }
        DurationUnit durationUnitM22795getStorageUnitimpl = m22795getStorageUnitimpl(j2);
        return DurationKt.toDuration(m22813toDoubleimpl(j2, durationUnitM22795getStorageUnitimpl) * d2, durationUnitM22795getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m22808timesUwyO8pc(long j2, int i2) {
        if (m22802isInfiniteimpl(j2)) {
            if (i2 != 0) {
                return i2 > 0 ? j2 : m22821unaryMinusUwyO8pc(j2);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i2 == 0) {
            return ZERO;
        }
        long jM22797getValueimpl = m22797getValueimpl(j2);
        long j3 = i2;
        long j4 = jM22797getValueimpl * j3;
        if (!m22801isInNanosimpl(j2)) {
            if (j4 / j3 == jM22797getValueimpl) {
                return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j4, new LongRange(-4611686018427387903L, 4611686018427387903L)));
            }
            return MathKt__MathJVMKt.getSign(i2) * MathKt__MathJVMKt.getSign(jM22797getValueimpl) > 0 ? INFINITE : NEG_INFINITE;
        }
        if (-2147483647L <= jM22797getValueimpl && jM22797getValueimpl < 2147483648L) {
            return DurationKt.durationOfNanos(j4);
        }
        if (j4 / j3 == jM22797getValueimpl) {
            return DurationKt.durationOfNanosNormalized(j4);
        }
        long jNanosToMillis = DurationKt.nanosToMillis(jM22797getValueimpl);
        long j5 = jNanosToMillis * j3;
        long jNanosToMillis2 = DurationKt.nanosToMillis((jM22797getValueimpl - DurationKt.millisToNanos(jNanosToMillis)) * j3) + j5;
        if (j5 / j3 != jNanosToMillis || (jNanosToMillis2 ^ j5) < 0) {
            return MathKt__MathJVMKt.getSign(i2) * MathKt__MathJVMKt.getSign(jM22797getValueimpl) > 0 ? INFINITE : NEG_INFINITE;
        }
        return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(jNanosToMillis2, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m22809toComponentsimpl(long j2, Function2<? super Long, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m22791getInWholeSecondsimpl(j2)), Integer.valueOf(m22793getNanosecondsComponentimpl(j2)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m22810toComponentsimpl(long j2, Function3<? super Long, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m22789getInWholeMinutesimpl(j2)), Integer.valueOf(m22794getSecondsComponentimpl(j2)), Integer.valueOf(m22793getNanosecondsComponentimpl(j2)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m22811toComponentsimpl(long j2, Function4<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m22786getInWholeHoursimpl(j2)), Integer.valueOf(m22792getMinutesComponentimpl(j2)), Integer.valueOf(m22794getSecondsComponentimpl(j2)), Integer.valueOf(m22793getNanosecondsComponentimpl(j2)));
    }

    /* JADX INFO: renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m22812toComponentsimpl(long j2, Function5<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m22785getInWholeDaysimpl(j2)), Integer.valueOf(m22784getHoursComponentimpl(j2)), Integer.valueOf(m22792getMinutesComponentimpl(j2)), Integer.valueOf(m22794getSecondsComponentimpl(j2)), Integer.valueOf(m22793getNanosecondsComponentimpl(j2)));
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m22813toDoubleimpl(long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j2 == INFINITE) {
            return Double.POSITIVE_INFINITY;
        }
        if (j2 == NEG_INFINITE) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m22797getValueimpl(j2), m22795getStorageUnitimpl(j2), unit);
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m22814toIntimpl(long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (int) RangesKt___RangesKt.coerceIn(m22816toLongimpl(j2, unit), SieveCacheKt.NodeMetaAndPreviousMask, SieveCacheKt.NodeLinkMask);
    }

    /* JADX INFO: renamed from: toIsoString-impl, reason: not valid java name */
    public static final String m22815toIsoStringimpl(long j2) {
        StringBuilder sb = new StringBuilder();
        if (m22803isNegativeimpl(j2)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM22783getAbsoluteValueUwyO8pc = m22783getAbsoluteValueUwyO8pc(j2);
        long jM22786getInWholeHoursimpl = m22786getInWholeHoursimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22792getMinutesComponentimpl = m22792getMinutesComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22794getSecondsComponentimpl = m22794getSecondsComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22793getNanosecondsComponentimpl = m22793getNanosecondsComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        long j3 = m22802isInfiniteimpl(j2) ? 9999999999999L : jM22786getInWholeHoursimpl;
        boolean z2 = false;
        boolean z3 = j3 != 0;
        boolean z4 = (iM22794getSecondsComponentimpl == 0 && iM22793getNanosecondsComponentimpl == 0) ? false : true;
        if (iM22792getMinutesComponentimpl != 0 || (z4 && z3)) {
            z2 = true;
        }
        if (z3) {
            sb.append(j3);
            sb.append('H');
        }
        if (z2) {
            sb.append(iM22792getMinutesComponentimpl);
            sb.append(GMTDateParser.MONTH);
        }
        if (z4 || (!z3 && !z2)) {
            m22774appendFractionalimpl(j2, sb, iM22794getSecondsComponentimpl, iM22793getNanosecondsComponentimpl, 9, "S", true);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m22816toLongimpl(long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j2 == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j2 == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m22797getValueimpl(j2), m22795getStorageUnitimpl(j2), unit);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m22817toStringimpl(long j2) {
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == INFINITE) {
            return "Infinity";
        }
        if (j2 == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean zM22803isNegativeimpl = m22803isNegativeimpl(j2);
        StringBuilder sb = new StringBuilder();
        if (zM22803isNegativeimpl) {
            sb.append('-');
        }
        long jM22783getAbsoluteValueUwyO8pc = m22783getAbsoluteValueUwyO8pc(j2);
        long jM22785getInWholeDaysimpl = m22785getInWholeDaysimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22784getHoursComponentimpl = m22784getHoursComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22792getMinutesComponentimpl = m22792getMinutesComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22794getSecondsComponentimpl = m22794getSecondsComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int iM22793getNanosecondsComponentimpl = m22793getNanosecondsComponentimpl(jM22783getAbsoluteValueUwyO8pc);
        int i2 = 0;
        boolean z2 = jM22785getInWholeDaysimpl != 0;
        boolean z3 = iM22784getHoursComponentimpl != 0;
        boolean z4 = iM22792getMinutesComponentimpl != 0;
        boolean z5 = (iM22794getSecondsComponentimpl == 0 && iM22793getNanosecondsComponentimpl == 0) ? false : true;
        if (z2) {
            sb.append(jM22785getInWholeDaysimpl);
            sb.append(GMTDateParser.DAY_OF_MONTH);
            i2 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(iM22784getHoursComponentimpl);
            sb.append(GMTDateParser.HOURS);
            i2 = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(iM22792getMinutesComponentimpl);
            sb.append(GMTDateParser.MINUTES);
            i2 = i4;
        }
        if (z5) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (iM22794getSecondsComponentimpl != 0 || z2 || z3 || z4) {
                m22774appendFractionalimpl(j2, sb, iM22794getSecondsComponentimpl, iM22793getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM22793getNanosecondsComponentimpl >= 1000000) {
                m22774appendFractionalimpl(j2, sb, iM22793getNanosecondsComponentimpl / 1000000, iM22793getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (iM22793getNanosecondsComponentimpl >= 1000) {
                m22774appendFractionalimpl(j2, sb, iM22793getNanosecondsComponentimpl / 1000, iM22793getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(iM22793getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (zM22803isNegativeimpl && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static final String m22818toStringimpl(long j2, DurationUnit unit, int i2) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "decimals must be not negative, but was ").toString());
        }
        double dM22813toDoubleimpl = m22813toDoubleimpl(j2, unit);
        if (Double.isInfinite(dM22813toDoubleimpl)) {
            return String.valueOf(dM22813toDoubleimpl);
        }
        return DurationJvmKt.formatToExactDecimals(dM22813toDoubleimpl, RangesKt___RangesKt.coerceAtMost(i2, 12)) + DurationUnitKt__DurationUnitKt.shortName(unit);
    }

    /* JADX INFO: renamed from: toString-impl$default, reason: not valid java name */
    public static /* synthetic */ String m22819toStringimpl$default(long j2, DurationUnit durationUnit, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m22818toStringimpl(j2, durationUnit, i2);
    }

    /* JADX INFO: renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m22820truncateToUwyO8pc$kotlin_stdlib(long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit durationUnitM22795getStorageUnitimpl = m22795getStorageUnitimpl(j2);
        if (unit.compareTo(durationUnitM22795getStorageUnitimpl) <= 0 || m22802isInfiniteimpl(j2)) {
            return j2;
        }
        return DurationKt.toDuration(m22797getValueimpl(j2) - (m22797getValueimpl(j2) % DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, unit, durationUnitM22795getStorageUnitimpl)), durationUnitM22795getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m22821unaryMinusUwyO8pc(long j2) {
        return DurationKt.durationOf(-m22797getValueimpl(j2), ((int) j2) & 1);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Duration duration) {
        return m22776compareToLRDsOJo(this.rawValue, duration.rawValue);
    }

    public final boolean equals(Object obj) {
        return m22781equalsimpl(this.rawValue, obj);
    }

    public final int hashCode() {
        return m22798hashCodeimpl(this.rawValue);
    }

    public final String toString() {
        return m22817toStringimpl(this.rawValue);
    }
}
