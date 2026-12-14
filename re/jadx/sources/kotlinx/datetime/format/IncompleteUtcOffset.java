package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.UtcOffsetJvmKt;
import kotlinx.datetime.internal.format.parser.Copyable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/datetime/format/IncompleteUtcOffset;", "Lkotlinx/datetime/format/UtcOffsetFieldContainer;", "Lkotlinx/datetime/internal/format/parser/Copyable;", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IncompleteUtcOffset implements UtcOffsetFieldContainer, Copyable<IncompleteUtcOffset> {
    public Boolean isNegative;
    public Integer minutesOfHour;
    public Integer secondsOfMinute;
    public Integer totalHoursAbs;

    public IncompleteUtcOffset() {
        this(null, null, null, null);
    }

    public IncompleteUtcOffset(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.isNegative = bool;
        this.totalHoursAbs = num;
        this.minutesOfHour = num2;
        this.secondsOfMinute = num3;
    }

    @Override // kotlinx.datetime.internal.format.parser.Copyable
    public final IncompleteUtcOffset copy() {
        return new IncompleteUtcOffset(this.isNegative, this.totalHoursAbs, this.minutesOfHour, this.secondsOfMinute);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IncompleteUtcOffset)) {
            return false;
        }
        IncompleteUtcOffset incompleteUtcOffset = (IncompleteUtcOffset) obj;
        return Intrinsics.areEqual(this.isNegative, incompleteUtcOffset.isNegative) && Intrinsics.areEqual(this.totalHoursAbs, incompleteUtcOffset.totalHoursAbs) && Intrinsics.areEqual(this.minutesOfHour, incompleteUtcOffset.minutesOfHour) && Intrinsics.areEqual(this.secondsOfMinute, incompleteUtcOffset.secondsOfMinute);
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final Integer getMinutesOfHour() {
        return this.minutesOfHour;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final Integer getSecondsOfMinute() {
        return this.secondsOfMinute;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final Integer getTotalHoursAbs() {
        return this.totalHoursAbs;
    }

    public final int hashCode() {
        Boolean bool = this.isNegative;
        int iHashCode = bool != null ? bool.hashCode() : 0;
        Integer num = this.totalHoursAbs;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        Integer num2 = this.minutesOfHour;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        Integer num3 = this.secondsOfMinute;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    /* JADX INFO: renamed from: isNegative, reason: from getter */
    public final Boolean getIsNegative() {
        return this.isNegative;
    }

    public final void populateFrom(UtcOffset offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.isNegative = Boolean.valueOf(offset.getTotalSeconds() < 0);
        int iAbs = Math.abs(offset.getTotalSeconds());
        this.totalHoursAbs = Integer.valueOf(iAbs / 3600);
        this.minutesOfHour = Integer.valueOf((iAbs / 60) % 60);
        this.secondsOfMinute = Integer.valueOf(iAbs % 60);
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void setMinutesOfHour(Integer num) {
        this.minutesOfHour = num;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void setNegative(Boolean bool) {
        this.isNegative = bool;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void setSecondsOfMinute(Integer num) {
        this.secondsOfMinute = num;
    }

    @Override // kotlinx.datetime.format.UtcOffsetFieldContainer
    public final void setTotalHoursAbs(Integer num) {
        this.totalHoursAbs = num;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        Boolean bool = this.isNegative;
        if (bool != null) {
            str = bool.booleanValue() ? "-" : "+";
        } else {
            str = " ";
        }
        sb.append(str);
        Object obj = this.totalHoursAbs;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(AbstractJsonLexerKt.COLON);
        Object obj2 = this.minutesOfHour;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(AbstractJsonLexerKt.COLON);
        Integer num = this.secondsOfMinute;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    public final UtcOffset toUtcOffset() {
        int i2 = Intrinsics.areEqual(this.isNegative, Boolean.TRUE) ? -1 : 1;
        Integer num = this.totalHoursAbs;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * i2) : null;
        Integer num2 = this.minutesOfHour;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(num2.intValue() * i2) : null;
        Integer num3 = this.secondsOfMinute;
        return UtcOffsetJvmKt.UtcOffset(numValueOf, numValueOf2, num3 != null ? Integer.valueOf(num3.intValue() * i2) : null);
    }
}
