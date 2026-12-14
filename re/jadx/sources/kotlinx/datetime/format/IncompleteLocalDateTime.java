package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.DecimalFraction;
import kotlinx.datetime.internal.format.parser.Copyable;

/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/datetime/format/IncompleteLocalDateTime;", "", "Lkotlinx/datetime/format/DateFieldContainer;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IncompleteLocalDateTime implements DateFieldContainer, TimeFieldContainer, Copyable<IncompleteLocalDateTime> {
    public final IncompleteLocalDate date;
    public final IncompleteLocalTime time;

    public IncompleteLocalDateTime() {
        this(0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IncompleteLocalDateTime(int i2) {
        int i3 = 0;
        this(new IncompleteLocalDate(i3), new IncompleteLocalTime(i3));
    }

    public IncompleteLocalDateTime(IncompleteLocalDate date, IncompleteLocalTime time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        this.date = date;
        this.time = time;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    public final IncompleteLocalDateTime copy() {
        return new IncompleteLocalDateTime(this.date.copy(), this.time.copy());
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final AmPmMarker getAmPm() {
        return this.time.amPm;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final Integer getDayOfMonth() {
        return this.date.dayOfMonth;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final Integer getDayOfYear() {
        return this.date.dayOfYear;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final DecimalFraction getFractionOfSecond() {
        IncompleteLocalTime incompleteLocalTime = this.time;
        incompleteLocalTime.getClass();
        return TimeFieldContainer.DefaultImpls.getFractionOfSecond(incompleteLocalTime);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getHour() {
        return this.time.hour;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getHourOfAmPm() {
        return this.time.hourOfAmPm;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final Integer getIsoDayOfWeek() {
        return this.date.isoDayOfWeek;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getMinute() {
        return this.time.minute;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final Integer getMonthNumber() {
        return this.date.monthNumber;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getNanosecond() {
        return this.time.nanosecond;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final Integer getSecond() {
        return this.time.second;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final Integer getYear() {
        return this.date.year;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setAmPm(AmPmMarker amPmMarker) {
        this.time.amPm = amPmMarker;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void setDayOfMonth(Integer num) {
        this.date.dayOfMonth = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void setDayOfYear(Integer num) {
        this.date.dayOfYear = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setFractionOfSecond(DecimalFraction decimalFraction) {
        IncompleteLocalTime incompleteLocalTime = this.time;
        incompleteLocalTime.getClass();
        TimeFieldContainer.DefaultImpls.setFractionOfSecond(incompleteLocalTime, decimalFraction);
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setHour(Integer num) {
        this.time.hour = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setHourOfAmPm(Integer num) {
        this.time.hourOfAmPm = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void setIsoDayOfWeek(Integer num) {
        this.date.isoDayOfWeek = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setMinute(Integer num) {
        this.time.minute = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void setMonthNumber(Integer num) {
        this.date.monthNumber = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setNanosecond(Integer num) {
        this.time.nanosecond = num;
    }

    @Override // kotlinx.datetime.format.TimeFieldContainer
    public final void setSecond(Integer num) {
        this.time.second = num;
    }

    @Override // kotlinx.datetime.format.DateFieldContainer
    public final void setYear(Integer num) {
        this.date.year = num;
    }
}
