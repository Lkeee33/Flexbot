package kotlinx.datetime.format;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.parser.Copyable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/format/IncompleteLocalTime;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IncompleteLocalTime implements TimeFieldContainer, Copyable<IncompleteLocalTime> {
    public AmPmMarker amPm;
    public Integer hour;
    public Integer hourOfAmPm;
    public Integer minute;
    public Integer nanosecond;
    public Integer second;

    public IncompleteLocalTime() {
        this(0);
    }

    public /* synthetic */ IncompleteLocalTime(int i2) {
        this(null, null, null, null, null, null);
    }

    public IncompleteLocalTime(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5) {
        this.hour = num;
        this.hourOfAmPm = num2;
        this.amPm = amPmMarker;
        this.minute = num3;
        this.second = num4;
        this.nanosecond = num5;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    public final IncompleteLocalTime copy() {
        return new IncompleteLocalTime(this.hour, this.hourOfAmPm, this.amPm, this.minute, this.second, this.nanosecond);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IncompleteLocalTime)) {
            return false;
        }
        IncompleteLocalTime incompleteLocalTime = (IncompleteLocalTime) obj;
        return Intrinsics.areEqual(this.hour, incompleteLocalTime.hour) && Intrinsics.areEqual(this.hourOfAmPm, incompleteLocalTime.hourOfAmPm) && this.amPm == incompleteLocalTime.amPm && Intrinsics.areEqual(this.minute, incompleteLocalTime.minute) && Intrinsics.areEqual(this.second, incompleteLocalTime.second) && Intrinsics.areEqual(this.nanosecond, incompleteLocalTime.nanosecond);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final AmPmMarker getAmPm() {
        return this.amPm;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final DecimalFraction getFractionOfSecond() {
        return TimeFieldContainer.DefaultImpls.getFractionOfSecond(this);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getHour() {
        return this.hour;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getHourOfAmPm() {
        return this.hourOfAmPm;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getMinute() {
        return this.minute;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getNanosecond() {
        return this.nanosecond;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getSecond() {
        return this.second;
    }

    public final int hashCode() {
        Integer num = this.hour;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.hourOfAmPm;
        int iIntValue2 = ((num2 != null ? num2.intValue() : 0) * 31) + iIntValue;
        AmPmMarker amPmMarker = this.amPm;
        int iHashCode = ((amPmMarker != null ? amPmMarker.hashCode() : 0) * 31) + iIntValue2;
        Integer num3 = this.minute;
        int iIntValue3 = ((num3 != null ? num3.intValue() : 0) * 31) + iHashCode;
        Integer num4 = this.second;
        int iIntValue4 = ((num4 != null ? num4.intValue() : 0) * 31) + iIntValue3;
        Integer num5 = this.nanosecond;
        return iIntValue4 + (num5 != null ? num5.intValue() : 0);
    }

    public final void populateFrom(LocalTime localTime) {
        Intrinsics.checkNotNullParameter(localTime, "localTime");
        this.hour = Integer.valueOf(localTime.getHour());
        this.hourOfAmPm = Integer.valueOf(((localTime.getHour() + 11) % 12) + 1);
        this.amPm = localTime.getHour() >= 12 ? AmPmMarker.PM : AmPmMarker.AM;
        this.minute = Integer.valueOf(localTime.getMinute());
        this.second = Integer.valueOf(localTime.getSecond());
        this.nanosecond = Integer.valueOf(localTime.getNanosecond());
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setAmPm(AmPmMarker amPmMarker) {
        this.amPm = amPmMarker;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setFractionOfSecond(DecimalFraction decimalFraction) {
        TimeFieldContainer.DefaultImpls.setFractionOfSecond(this, decimalFraction);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setHour(Integer num) {
        this.hour = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setHourOfAmPm(Integer num) {
        this.hourOfAmPm = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setMinute(Integer num) {
        this.minute = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setNanosecond(Integer num) {
        this.nanosecond = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setSecond(Integer num) {
        this.second = num;
    }

    public final LocalTime toLocalTime() {
        int iIntValue;
        int iIntValue2;
        Integer num = this.hour;
        if (num != null) {
            iIntValue = num.intValue();
            Integer num2 = this.hourOfAmPm;
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = num2.intValue())) {
                throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(iIntValue, iIntValue2, "Inconsistent hour and hour-of-am-pm: hour is ", ", but hour-of-am-pm is ").toString());
            }
            AmPmMarker amPmMarker = this.amPm;
            if (amPmMarker != null) {
                if ((amPmMarker == AmPmMarker.PM) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + amPmMarker).toString());
                }
            }
        } else {
            Integer num3 = this.hourOfAmPm;
            Integer numValueOf = null;
            if (num3 != null) {
                int iIntValue3 = num3.intValue();
                AmPmMarker amPmMarker2 = this.amPm;
                if (amPmMarker2 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (amPmMarker2 != AmPmMarker.PM ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                Intrinsics.checkNotNullParameter("Incomplete time: missing hour", "message");
                throw new DateTimeFormatException("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        int iIntValue4 = ((Number) LocalDateFormatKt.requireParsedField(this.minute, "minute")).intValue();
        Integer num4 = this.second;
        int iIntValue5 = num4 != null ? num4.intValue() : 0;
        Integer num5 = this.nanosecond;
        return new LocalTime(iIntValue, iIntValue4, iIntValue5, num5 != null ? num5.intValue() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    public final String toString() {
        String strPadStart;
        StringBuilder sb = new StringBuilder();
        Object obj = this.hour;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(AbstractJsonLexerKt.COLON);
        Object obj2 = this.minute;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(AbstractJsonLexerKt.COLON);
        Integer num = this.second;
        sb.append(num != null ? num : "??");
        sb.append('.');
        Integer num2 = this.nanosecond;
        if (num2 != null) {
            String strValueOf = String.valueOf(num2.intValue());
            strPadStart = StringsKt__StringsKt.padStart(strValueOf, 9 - strValueOf.length(), '0');
            if (strPadStart == null) {
                strPadStart = "???";
            }
        } else {
            strPadStart = "???";
        }
        sb.append(strPadStart);
        return sb.toString();
    }
}
