package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/lmmaps/poisearch/OpenHours;", "", "days", "", "Lcom/amazon/lmmaps/poisearch/OpenHours$Day;", "openTime", "Lcom/amazon/lmmaps/poisearch/OpenHours$ClockTime;", "closeTime", "<init>", "(Ljava/util/List;Lcom/amazon/lmmaps/poisearch/OpenHours$ClockTime;Lcom/amazon/lmmaps/poisearch/OpenHours$ClockTime;)V", "getDays", "()Ljava/util/List;", "getOpenTime", "()Lcom/amazon/lmmaps/poisearch/OpenHours$ClockTime;", "getCloseTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Day", "ClockTime", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OpenHours {
    private final ClockTime closeTime;
    private final List<Day> days;
    private final ClockTime openTime;

    /* JADX INFO: compiled from: PoiSearchService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lmmaps/poisearch/OpenHours$ClockTime;", "", "hour", "", "minute", "<init>", "(II)V", "getHour", "()I", "getMinute", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClockTime {
        private final int hour;
        private final int minute;

        public ClockTime(int i2, int i3) {
            this.hour = i2;
            this.minute = i3;
        }

        public static /* synthetic */ ClockTime copy$default(ClockTime clockTime, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = clockTime.hour;
            }
            if ((i4 & 2) != 0) {
                i3 = clockTime.minute;
            }
            return clockTime.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHour() {
            return this.hour;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMinute() {
            return this.minute;
        }

        public final ClockTime copy(int hour, int minute) {
            return new ClockTime(hour, minute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClockTime)) {
                return false;
            }
            ClockTime clockTime = (ClockTime) other;
            return this.hour == clockTime.hour && this.minute == clockTime.minute;
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public int hashCode() {
            return Integer.hashCode(this.minute) + (Integer.hashCode(this.hour) * 31);
        }

        public String toString() {
            return ExternalValue$$ExternalSyntheticOutline0.m("ClockTime(hour=", this.hour, ", minute=", this.minute, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PoiSearchService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/lmmaps/poisearch/OpenHours$Day;", "", "<init>", "(Ljava/lang/String;I)V", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Day {
        Monday,
        Tuesday,
        Wednesday,
        Thursday,
        Friday,
        Saturday,
        Sunday;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Day> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OpenHours(List<? extends Day> days, ClockTime openTime, ClockTime closeTime) {
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(openTime, "openTime");
        Intrinsics.checkNotNullParameter(closeTime, "closeTime");
        this.days = days;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenHours copy$default(OpenHours openHours, List list, ClockTime clockTime, ClockTime clockTime2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = openHours.days;
        }
        if ((i2 & 2) != 0) {
            clockTime = openHours.openTime;
        }
        if ((i2 & 4) != 0) {
            clockTime2 = openHours.closeTime;
        }
        return openHours.copy(list, clockTime, clockTime2);
    }

    public final List<Day> component1() {
        return this.days;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ClockTime getOpenTime() {
        return this.openTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClockTime getCloseTime() {
        return this.closeTime;
    }

    public final OpenHours copy(List<? extends Day> days, ClockTime openTime, ClockTime closeTime) {
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(openTime, "openTime");
        Intrinsics.checkNotNullParameter(closeTime, "closeTime");
        return new OpenHours(days, openTime, closeTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenHours)) {
            return false;
        }
        OpenHours openHours = (OpenHours) other;
        return Intrinsics.areEqual(this.days, openHours.days) && Intrinsics.areEqual(this.openTime, openHours.openTime) && Intrinsics.areEqual(this.closeTime, openHours.closeTime);
    }

    public final ClockTime getCloseTime() {
        return this.closeTime;
    }

    public final List<Day> getDays() {
        return this.days;
    }

    public final ClockTime getOpenTime() {
        return this.openTime;
    }

    public int hashCode() {
        return this.closeTime.hashCode() + ((this.openTime.hashCode() + (this.days.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "OpenHours(days=" + this.days + ", openTime=" + this.openTime + ", closeTime=" + this.closeTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
