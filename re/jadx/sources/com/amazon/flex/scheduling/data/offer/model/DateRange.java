package com.amazon.flex.scheduling.data.offer.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferQuery.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/DateRange;", "", "<init>", "()V", "WindowDayRange", "FullDateRange", "Lcom/amazon/flex/scheduling/data/offer/model/DateRange$FullDateRange;", "Lcom/amazon/flex/scheduling/data/offer/model/DateRange$WindowDayRange;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DateRange {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OfferQuery.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/DateRange$FullDateRange;", "Lcom/amazon/flex/scheduling/data/offer/model/DateRange;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FullDateRange extends DateRange {
        public static final int $stable = 0;
        public static final FullDateRange INSTANCE = new FullDateRange();

        private FullDateRange() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FullDateRange);
        }

        public int hashCode() {
            return -1627130776;
        }

        public String toString() {
            return "FullDateRange";
        }
    }

    /* JADX INFO: compiled from: OfferQuery.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/DateRange$WindowDayRange;", "Lcom/amazon/flex/scheduling/data/offer/model/DateRange;", "dayList", "", "Ljava/time/LocalDate;", "<init>", "(Ljava/util/List;)V", "getDayList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WindowDayRange extends DateRange {
        public static final int $stable = 8;
        private final List<LocalDate> dayList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WindowDayRange(List<LocalDate> dayList) {
            super(null);
            Intrinsics.checkNotNullParameter(dayList, "dayList");
            this.dayList = dayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WindowDayRange copy$default(WindowDayRange windowDayRange, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = windowDayRange.dayList;
            }
            return windowDayRange.copy(list);
        }

        public final List<LocalDate> component1() {
            return this.dayList;
        }

        public final WindowDayRange copy(List<LocalDate> dayList) {
            Intrinsics.checkNotNullParameter(dayList, "dayList");
            return new WindowDayRange(dayList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WindowDayRange) && Intrinsics.areEqual(this.dayList, ((WindowDayRange) other).dayList);
        }

        public final List<LocalDate> getDayList() {
            return this.dayList;
        }

        public int hashCode() {
            return this.dayList.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("WindowDayRange(dayList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.dayList);
        }
    }

    private DateRange() {
    }

    public /* synthetic */ DateRange(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
