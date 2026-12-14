package kotlinx.datetime;

import androidx.collection.SieveCacheKt;
import androidx.exifinterface.media.ExifInterface;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.datetime.internal.MathJvmKt;
import kotlinx.datetime.serializers.DateTimePeriodIso8601Serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: DateTimePeriod.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000  2\u00020\u0001:\u0001 B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0012\u0010\u0011\u001a\u00020\u0004X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0012\u0010\u0013\u001a\u00020\u0014X \u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006\u0082\u0001\u0002!\"¨\u0006#"}, d2 = {"Lkotlinx/datetime/DateTimePeriod;", "", "()V", "days", "", "getDays", "()I", "hours", "getHours", "minutes", "getMinutes", "months", "getMonths", "nanoseconds", "getNanoseconds", "seconds", "getSeconds", "totalMonths", "getTotalMonths$kotlinx_datetime", "totalNanoseconds", "", "getTotalNanoseconds$kotlinx_datetime", "()J", "years", "getYears", "allNonpositive", "", "equals", "other", "hashCode", "toString", "", "Companion", "Lkotlinx/datetime/DatePeriod;", "Lkotlinx/datetime/DateTimePeriodImpl;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Serializable(with = DateTimePeriodIso8601Serializer.class)
public abstract class DateTimePeriod {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: DateTimePeriod.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/datetime/DateTimePeriod$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/datetime/DateTimePeriod;", "serializer", "()Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:102:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:106:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:108:0x01ed  */
        /* JADX WARN: Code duplicated, block: B:110:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:112:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:115:0x020f  */
        /* JADX WARN: Code duplicated, block: B:117:0x0214  */
        /* JADX WARN: Code duplicated, block: B:120:0x022d  */
        /* JADX WARN: Code duplicated, block: B:122:0x0231  */
        /* JADX WARN: Code duplicated, block: B:124:0x0234  */
        /* JADX WARN: Code duplicated, block: B:127:0x024c  */
        /* JADX WARN: Code duplicated, block: B:129:0x0250  */
        /* JADX WARN: Code duplicated, block: B:131:0x0253  */
        /* JADX WARN: Code duplicated, block: B:134:0x0269  */
        /* JADX WARN: Code duplicated, block: B:136:0x026d  */
        /* JADX WARN: Code duplicated, block: B:143:0x028e  */
        /* JADX WARN: Code duplicated, block: B:145:0x0294  */
        /* JADX WARN: Code duplicated, block: B:152:0x02b2  */
        /* JADX WARN: Code duplicated, block: B:159:0x02c3  */
        /* JADX WARN: Code duplicated, block: B:169:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:171:0x030f  */
        /* JADX WARN: Code duplicated, block: B:202:0x036c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:203:0x01e0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:204:0x0206 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:205:0x0224 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x0243 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:207:0x0260 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:213:0x0348 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:214:0x033d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:215:0x0332 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:227:0x01af A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x017e  */
        /* JADX WARN: Code duplicated, block: B:98:0x01bb  */
        public static DateTimePeriod parse(String text) {
            char c2;
            char c3;
            int i2;
            int i3;
            char cCharAt;
            int i4;
            int i5;
            long j2;
            char upperCase;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            char cCharAt2;
            char cCharAt3;
            Intrinsics.checkNotNullParameter(text, "text");
            int i11 = 0;
            char c4 = 0;
            int i12 = 1;
            int i13 = 0;
            int i14 = 0;
            boolean z2 = false;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            while (i11 < text.length()) {
                i20 = i20;
                i19 = i19;
                i18 = i18;
                i16 = i16;
                i15 = i15;
                if (c4 == 0) {
                    int i21 = i11 + 1;
                    if (i21 >= text.length() && (text.charAt(i11) == '+' || text.charAt(i11) == '-')) {
                        parse$parseException("Unexpected end of string; 'P' designator is required", i11);
                        throw new KotlinNothingValueException();
                    }
                    char cCharAt4 = text.charAt(i11);
                    if (cCharAt4 == '+') {
                        c2 = '-';
                    } else {
                        c2 = '-';
                        if (cCharAt4 != '-') {
                            if (cCharAt4 != 'P') {
                                parse$parseException("Expected '+', '-', 'P', got '" + text.charAt(i11) + '\'', i11);
                                throw new KotlinNothingValueException();
                            }
                            i11 = i21;
                        }
                        i15 = i15;
                        i16 = i16;
                        i18 = i18;
                        i19 = i19;
                        i20 = i20;
                        c4 = 1;
                    }
                    if (text.charAt(i11) == c2) {
                        i12 = -1;
                    }
                    if (text.charAt(i21) != 'P') {
                        parse$parseException("Expected 'P', got '" + text.charAt(i21) + '\'', i21);
                        throw new KotlinNothingValueException();
                    }
                    i11 += 2;
                    i15 = i15;
                    i16 = i16;
                    i18 = i18;
                    i19 = i19;
                    i20 = i20;
                    c4 = 1;
                } else {
                    char cCharAt5 = text.charAt(i11);
                    if (cCharAt5 == '+') {
                        c3 = '-';
                    } else {
                        c3 = '-';
                        if (cCharAt5 != '-') {
                            if (('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 != 'T') {
                                i3 = i11;
                                i2 = i12;
                                long jSafeAdd = 0;
                                i4 = i12;
                                while (true) {
                                    if (i3 < text.length()) {
                                        i5 = i13;
                                        break;
                                    }
                                    cCharAt3 = text.charAt(i3);
                                    i5 = i13;
                                    if ('0' > cCharAt3 || cCharAt3 >= ':') {
                                        break;
                                    }
                                    try {
                                        jSafeAdd = MathJvmKt.safeAdd(MathJvmKt.safeMultiply(jSafeAdd, 10L), text.charAt(i3) - '0');
                                        i3++;
                                        i13 = i5;
                                    } catch (ArithmeticException unused) {
                                        parse$parseException("The number is too large", i11);
                                        throw new KotlinNothingValueException();
                                    }
                                }
                                j2 = jSafeAdd * ((long) i2);
                                if (i3 != text.length()) {
                                    parse$parseException("Expected a designator after the numerical value", i3);
                                    throw new KotlinNothingValueException();
                                }
                                upperCase = Character.toUpperCase(text.charAt(i3));
                                i6 = i2;
                                i7 = i14;
                                if (upperCase == 'Y') {
                                    if (upperCase == 'M') {
                                        if (c4 >= 6) {
                                            if (c4 < '\b') {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            c4 = '\b';
                                            i15 = i15;
                                            i16 = i16;
                                            i18 = i18;
                                            i20 = i20;
                                            i13 = i5;
                                            i14 = i7;
                                            i19 = parse$toIntThrowing(j2, i11, GMTDateParser.MONTH);
                                        } else {
                                            if (c4 < 3) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            c4 = 3;
                                            i15 = i15;
                                            i18 = i18;
                                            i19 = i19;
                                            i20 = i20;
                                            i13 = i5;
                                            i14 = i7;
                                            i16 = parse$toIntThrowing(j2, i11, GMTDateParser.MONTH);
                                        }
                                    } else if (upperCase == 'W') {
                                        if (c4 < 4) {
                                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                            throw new KotlinNothingValueException();
                                        }
                                        i14 = parse$toIntThrowing(j2, i11, 'W');
                                        c4 = 4;
                                        i15 = i15;
                                        i16 = i16;
                                        i18 = i18;
                                        i19 = i19;
                                        i20 = i20;
                                        i13 = i5;
                                    } else if (upperCase == 'D') {
                                        if (c4 < 5) {
                                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                            throw new KotlinNothingValueException();
                                        }
                                        i13 = parse$toIntThrowing(j2, i11, 'D');
                                        c4 = 5;
                                        i15 = i15;
                                    } else if (upperCase != 'H') {
                                        if (upperCase == 'S') {
                                            if (c4 < '\t' || c4 < 6) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            i10 = parse$toIntThrowing(j2, i11, 'S');
                                            c4 = '\t';
                                        } else {
                                            if (upperCase != '.' && upperCase != ',') {
                                                parse$parseException("Expected a designator after the numerical value", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            i8 = i3 + 1;
                                            if (i8 < text.length()) {
                                                parse$parseException("Expected designator 'S' after " + text.charAt(i3), i8);
                                                throw new KotlinNothingValueException();
                                            }
                                            i3 = i8;
                                            while (i3 < text.length() && '0' <= (cCharAt2 = text.charAt(i3)) && cCharAt2 < ':') {
                                                i3++;
                                            }
                                            i9 = i3 - i8;
                                            if (i9 <= 9) {
                                                parse$parseException("Only the nanosecond fractions of a second are supported", i8);
                                                throw new KotlinNothingValueException();
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            String strSubstring = text.substring(i8, i3);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                            sb.append(strSubstring);
                                            sb.append(StringsKt__StringsJVMKt.repeat(WebrtcBuildVersion.maint_version, 9 - i9));
                                            int i22 = Integer.parseInt(sb.toString(), CharsKt__CharJVMKt.checkRadix(10)) * i6;
                                            if (text.charAt(i3) == 'S') {
                                                parse$parseException("Expected the 'S' designator after a fraction", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            if (c4 < '\t' || c4 < 6) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                                throw new KotlinNothingValueException();
                                            }
                                            i10 = parse$toIntThrowing(j2, i11, 'S');
                                            i17 = i22;
                                            c4 = '\t';
                                        }
                                        i13 = i5;
                                        i14 = i7;
                                        i20 = i10;
                                    } else {
                                        if (c4 < 7 || c4 < 6) {
                                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                            throw new KotlinNothingValueException();
                                        }
                                        c4 = 7;
                                        i15 = i15;
                                        i16 = i16;
                                        i19 = i19;
                                        i20 = i20;
                                        i13 = i5;
                                        i14 = i7;
                                        i18 = parse$toIntThrowing(j2, i11, 'H');
                                    }
                                    i11 = i3 + 1;
                                    z2 = true;
                                    i12 = i4;
                                } else {
                                    if (c4 < 2) {
                                        parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                        throw new KotlinNothingValueException();
                                    }
                                    i15 = parse$toIntThrowing(j2, i11, GMTDateParser.YEAR);
                                    c4 = 2;
                                    i13 = i5;
                                }
                                i14 = i7;
                                i11 = i3 + 1;
                                z2 = true;
                                i12 = i4;
                            } else {
                                if (c4 >= 6) {
                                    parse$parseException("Only one 'T' designator is allowed", i11);
                                    throw new KotlinNothingValueException();
                                }
                                i11++;
                                i15 = i15;
                                i16 = i16;
                                i18 = i18;
                                i19 = i19;
                                i20 = i20;
                                c4 = 6;
                            }
                        }
                    }
                    i2 = text.charAt(i11) == c3 ? i12 * (-1) : i12;
                    i3 = i11 + 1;
                    if (i3 >= text.length() || '0' > (cCharAt = text.charAt(i3)) || cCharAt >= ':') {
                        parse$parseException("A number expected after '" + text.charAt(i3) + '\'', i3);
                        throw new KotlinNothingValueException();
                    }
                    long jSafeAdd2 = 0;
                    i4 = i12;
                    while (true) {
                        if (i3 < text.length()) {
                            i5 = i13;
                            break;
                        }
                        cCharAt3 = text.charAt(i3);
                        i5 = i13;
                        if ('0' > cCharAt3) {
                            break;
                        }
                        break;
                        break;
                        i3++;
                        i13 = i5;
                    }
                    j2 = jSafeAdd2 * ((long) i2);
                    if (i3 != text.length()) {
                        parse$parseException("Expected a designator after the numerical value", i3);
                        throw new KotlinNothingValueException();
                    }
                    upperCase = Character.toUpperCase(text.charAt(i3));
                    i6 = i2;
                    i7 = i14;
                    if (upperCase == 'Y') {
                        if (upperCase == 'M') {
                            if (c4 >= 6) {
                                if (c4 < '\b') {
                                    parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                    throw new KotlinNothingValueException();
                                }
                                c4 = '\b';
                                i15 = i15;
                                i16 = i16;
                                i18 = i18;
                                i20 = i20;
                                i13 = i5;
                                i14 = i7;
                                i19 = parse$toIntThrowing(j2, i11, GMTDateParser.MONTH);
                            } else {
                                if (c4 < 3) {
                                    parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                    throw new KotlinNothingValueException();
                                }
                                c4 = 3;
                                i15 = i15;
                                i18 = i18;
                                i19 = i19;
                                i20 = i20;
                                i13 = i5;
                                i14 = i7;
                                i16 = parse$toIntThrowing(j2, i11, GMTDateParser.MONTH);
                            }
                        } else if (upperCase == 'W') {
                            if (c4 < 4) {
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                throw new KotlinNothingValueException();
                            }
                            i14 = parse$toIntThrowing(j2, i11, 'W');
                            c4 = 4;
                            i15 = i15;
                            i16 = i16;
                            i18 = i18;
                            i19 = i19;
                            i20 = i20;
                            i13 = i5;
                        } else if (upperCase == 'D') {
                            if (c4 < 5) {
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                throw new KotlinNothingValueException();
                            }
                            i13 = parse$toIntThrowing(j2, i11, 'D');
                            c4 = 5;
                            i15 = i15;
                        } else {
                            if (upperCase != 'H') {
                                if (c4 < 7) {
                                }
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                throw new KotlinNothingValueException();
                            }
                            if (upperCase == 'S') {
                                if (c4 < '\t') {
                                }
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                                throw new KotlinNothingValueException();
                            }
                            if (upperCase != '.') {
                                parse$parseException("Expected a designator after the numerical value", i3);
                                throw new KotlinNothingValueException();
                            }
                            i8 = i3 + 1;
                            if (i8 < text.length()) {
                                parse$parseException("Expected designator 'S' after " + text.charAt(i3), i8);
                                throw new KotlinNothingValueException();
                            }
                            i3 = i8;
                            while (i3 < text.length()) {
                                i3++;
                            }
                            i9 = i3 - i8;
                            if (i9 <= 9) {
                                parse$parseException("Only the nanosecond fractions of a second are supported", i8);
                                throw new KotlinNothingValueException();
                            }
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring2 = text.substring(i8, i3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb2.append(strSubstring2);
                            sb2.append(StringsKt__StringsJVMKt.repeat(WebrtcBuildVersion.maint_version, 9 - i9));
                            int i23 = Integer.parseInt(sb2.toString(), CharsKt__CharJVMKt.checkRadix(10)) * i6;
                            if (text.charAt(i3) == 'S') {
                                parse$parseException("Expected the 'S' designator after a fraction", i3);
                                throw new KotlinNothingValueException();
                            }
                            if (c4 < '\t') {
                            }
                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                            throw new KotlinNothingValueException();
                            i13 = i5;
                            i14 = i7;
                            i20 = i10;
                        }
                        i11 = i3 + 1;
                        z2 = true;
                        i12 = i4;
                    } else {
                        if (c4 < 2) {
                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i3);
                            throw new KotlinNothingValueException();
                        }
                        i15 = parse$toIntThrowing(j2, i11, GMTDateParser.YEAR);
                        c4 = 2;
                        i13 = i5;
                    }
                    i14 = i7;
                    i11 = i3 + 1;
                    z2 = true;
                    i12 = i4;
                }
            }
            if (c4 == 0) {
                parse$parseException("Unexpected end of input; 'P' designator is required", i11);
                throw new KotlinNothingValueException();
            }
            if (c4 == 6) {
                parse$parseException("Unexpected end of input; at least one time component is required after 'T'", i11);
                throw new KotlinNothingValueException();
            }
            long j3 = ((long) i13) + ((long) (i14 * 7));
            if (SieveCacheKt.NodeMetaAndPreviousMask > j3 || j3 > SieveCacheKt.NodeLinkMask) {
                parse$parseException("The total number of days under 'D' and 'W' designators should fit into an Int", 0);
                throw new KotlinNothingValueException();
            }
            int i24 = (int) j3;
            if (z2) {
                return DateTimePeriodKt.DateTimePeriod(i15, i16, i24, i18, i19, i20, i17);
            }
            parse$parseException("At least one component is required, but none were found", 0);
            throw new KotlinNothingValueException();
        }

        private static final Void parse$parseException(String str, int i2) {
            throw new DateTimeFormatException(GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(i2, "Parse error at char ", ": ", str));
        }

        private static final int parse$toIntThrowing(long j2, int i2, char c2) {
            if (j2 >= SieveCacheKt.NodeMetaAndPreviousMask && j2 <= SieveCacheKt.NodeLinkMask) {
                return (int) j2;
            }
            parse$parseException("Value " + j2 + " does not fit into an Int, which is required for component '" + c2 + '\'', i2);
            throw new KotlinNothingValueException();
        }

        public final KSerializer<DateTimePeriod> serializer() {
            return DateTimePeriodIso8601Serializer.INSTANCE;
        }
    }

    private DateTimePeriod() {
    }

    public /* synthetic */ DateTimePeriod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final boolean allNonpositive() {
        if (getTotalMonths$kotlinx_datetime() > 0 || getDays() > 0 || getTotalNanoseconds$kotlinx_datetime() > 0) {
            return false;
        }
        return ((getTotalMonths$kotlinx_datetime() | getDays()) == 0 && getTotalNanoseconds$kotlinx_datetime() == 0) ? false : true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTimePeriod)) {
            return false;
        }
        DateTimePeriod dateTimePeriod = (DateTimePeriod) other;
        return getTotalMonths$kotlinx_datetime() == dateTimePeriod.getTotalMonths$kotlinx_datetime() && getDays() == dateTimePeriod.getDays() && getTotalNanoseconds$kotlinx_datetime() == dateTimePeriod.getTotalNanoseconds$kotlinx_datetime();
    }

    public abstract int getDays();

    public int getHours() {
        return (int) (getTotalNanoseconds$kotlinx_datetime() / 3600000000000L);
    }

    public int getMinutes() {
        return (int) ((getTotalNanoseconds$kotlinx_datetime() % 3600000000000L) / 60000000000L);
    }

    public final int getMonths() {
        return getTotalMonths$kotlinx_datetime() % 12;
    }

    public int getNanoseconds() {
        return (int) (getTotalNanoseconds$kotlinx_datetime() % ((long) 1000000000));
    }

    public int getSeconds() {
        return (int) ((getTotalNanoseconds$kotlinx_datetime() % 60000000000L) / ((long) 1000000000));
    }

    public abstract int getTotalMonths$kotlinx_datetime();

    public abstract long getTotalNanoseconds$kotlinx_datetime();

    public final int getYears() {
        return getTotalMonths$kotlinx_datetime() / 12;
    }

    public int hashCode() {
        return Long.hashCode(getTotalNanoseconds$kotlinx_datetime()) + ((getDays() + (getTotalMonths$kotlinx_datetime() * 31)) * 31);
    }

    public String toString() {
        int i2;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (allNonpositive()) {
            sb.append('-');
            i2 = -1;
        } else {
            i2 = 1;
        }
        sb.append('P');
        if (getYears() != 0) {
            sb.append(getYears() * i2);
            sb.append(GMTDateParser.YEAR);
        }
        if (getMonths() != 0) {
            sb.append(getMonths() * i2);
            sb.append(GMTDateParser.MONTH);
        }
        if (getDays() != 0) {
            sb.append(getDays() * i2);
            sb.append('D');
        }
        int hours = getHours();
        String str = "";
        String str2 = ExifInterface.GPS_DIRECTION_TRUE;
        if (hours != 0) {
            sb.append(ExifInterface.GPS_DIRECTION_TRUE);
            sb.append(getHours() * i2);
            sb.append('H');
            str2 = "";
        }
        if (getMinutes() != 0) {
            sb.append(str2);
            sb.append(getMinutes() * i2);
            sb.append(GMTDateParser.MONTH);
        } else {
            str = str2;
        }
        if ((getSeconds() | getNanoseconds()) != 0) {
            sb.append(str);
            if (getSeconds() != 0) {
                objValueOf = Integer.valueOf(getSeconds() * i2);
            } else {
                objValueOf = getNanoseconds() * i2 < 0 ? "-0" : WebrtcBuildVersion.maint_version;
            }
            sb.append(objValueOf);
            if (getNanoseconds() != 0) {
                sb.append('.');
                sb.append(StringsKt__StringsKt.padStart(String.valueOf(Math.abs(getNanoseconds())), 9, '0'));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
