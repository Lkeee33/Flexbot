package aws.smithy.kotlin.runtime.time;

import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.util.DateUtils;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: InstantJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Instant implements Comparable<Instant> {
    private static final DateTimeFormatter ISO_8601_CONDENSED;
    private static final DateTimeFormatter ISO_8601_CONDENSED_DATE;
    private static final Instant MAX_VALUE;
    private static final Instant MIN_VALUE;
    private static final ZoneId utcZone;
    public final java.time.Instant value;
    public static final Companion Companion = new Companion(0);
    private static final DateTimeFormatter RFC_5322_FIXED_DATE_TIME = InstantJVMKt.buildRfc5322Formatter();

    /* JADX INFO: compiled from: InstantJVM.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Laws/smithy/kotlin/runtime/time/Instant$Companion;", "", "<init>", "()V", "Ljava/time/format/DateTimeFormatter;", "RFC_5322_FIXED_DATE_TIME", "Ljava/time/format/DateTimeFormatter;", "Ljava/time/ZoneId;", "kotlin.jvm.PlatformType", "utcZone", "Ljava/time/ZoneId;", "ISO_8601_CONDENSED", "ISO_8601_CONDENSED_DATE", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static Instant fromEpochSeconds(int i2, long j2) {
            java.time.Instant instantOfEpochSecond = java.time.Instant.ofEpochSecond(j2, i2);
            Intrinsics.checkNotNullExpressionValue(instantOfEpochSecond, "ofEpochSecond(...)");
            return new Instant(instantOfEpochSecond);
        }

        public static /* synthetic */ Instant fromEpochSeconds$default(Companion companion, long j2, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            companion.getClass();
            return fromEpochSeconds(i2, j2);
        }

        public static Instant fromIso8601(String ts) {
            Intrinsics.checkNotNullParameter(ts, "ts");
            return InstantJVMKt.fromParsedDateTime(ParsersKt.parseIso8601(ts));
        }

        public static Instant now() {
            java.time.Instant instantNow = java.time.Instant.now();
            Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
            return new Instant(instantNow);
        }
    }

    /* JADX INFO: compiled from: InstantJVM.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimestampFormat.values().length];
            try {
                iArr[TimestampFormat.ISO_8601.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimestampFormat.ISO_8601_CONDENSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimestampFormat.ISO_8601_CONDENSED_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimestampFormat.ISO_8601_FULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimestampFormat.RFC_5322.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimestampFormat.EPOCH_SECONDS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ZoneId zoneIdOf = ZoneId.of("Z");
        utcZone = zoneIdOf;
        DateTimeFormatter dateTimeFormatterWithZone = DateTimeFormatter.ofPattern(DateUtils.COMPRESSED_DATE_PATTERN).withZone(zoneIdOf);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterWithZone, "withZone(...)");
        ISO_8601_CONDENSED = dateTimeFormatterWithZone;
        DateTimeFormatter dateTimeFormatterWithZone2 = DateTimeFormatter.ofPattern("yyyyMMdd").withZone(zoneIdOf);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterWithZone2, "withZone(...)");
        ISO_8601_CONDENSED_DATE = dateTimeFormatterWithZone2;
        java.time.Instant MIN = java.time.Instant.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        MIN_VALUE = new Instant(MIN);
        java.time.Instant MAX = java.time.Instant.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        MAX_VALUE = new Instant(MAX);
    }

    public Instant(java.time.Instant value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.value.compareTo(other.value);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            return Intrinsics.areEqual(this.value, ((Instant) obj).value);
        }
        return false;
    }

    public final String format(TimestampFormat fmt) {
        Intrinsics.checkNotNullParameter(fmt, "fmt");
        int i2 = WhenMappings.$EnumSwitchMapping$0[fmt.ordinal()];
        java.time.Instant instant = this.value;
        switch (i2) {
            case 1:
                String str = DateTimeFormatter.ISO_INSTANT.format(instant.truncatedTo(ChronoUnit.MICROS));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            case 2:
                String str2 = ISO_8601_CONDENSED.format(instant);
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            case 3:
                String str3 = ISO_8601_CONDENSED_DATE.format(instant);
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            case 4:
                String str4 = DateTimeFormatter.ISO_INSTANT.format(instant);
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                return str4;
            case 5:
                String str5 = RFC_5322_FIXED_DATE_TIME.format(ZonedDateTime.ofInstant(instant, ZoneOffset.UTC));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                return str5;
            case 6:
                StringBuffer stringBuffer = new StringBuffer(String.valueOf(instant.getEpochSecond()));
                if (instant.getNano() <= 0) {
                    String string = stringBuffer.toString();
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                stringBuffer.append(InstructionFileId.DOT);
                String strValueOf = String.valueOf(instant.getNano());
                stringBuffer.append(StringsKt__StringsJVMKt.repeat(WebrtcBuildVersion.maint_version, 9 - strValueOf.length()));
                stringBuffer.append(strValueOf);
                return StringsKt__StringsKt.trimEnd(stringBuffer, '0').toString();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m10516plusLRDsOJo(long j2) {
        long jM22791getInWholeSecondsimpl = Duration.m22791getInWholeSecondsimpl(j2);
        int iM22793getNanosecondsComponentimpl = Duration.m22793getNanosecondsComponentimpl(j2);
        Companion companion = Companion;
        java.time.Instant instant = this.value;
        long epochSecond = instant.getEpochSecond() + jM22791getInWholeSecondsimpl;
        int nano = instant.getNano() + iM22793getNanosecondsComponentimpl;
        companion.getClass();
        return Companion.fromEpochSeconds(nano, epochSecond);
    }

    public final String toString() {
        return format(TimestampFormat.ISO_8601);
    }
}
