package com.amazon.flex.scheduling.data.offer.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.dashboard.metrics.TodayDashboardMetricsFactory;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersMap.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", "", "<init>", "()V", TodayDashboardMetricsFactory.EXCLUSIVE, "ServiceArea", "Day", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$Day;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$Exclusive;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$ServiceArea;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GroupedBy {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OffersMap.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0082\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$Day;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", InquiryField.DateField.TYPE, "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDate;)V", "getDate", "()Ljava/time/LocalDate;", "hashCode", "", "equals", "", "other", "", "component1", "copy", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Day extends GroupedBy {
        public static final int $stable = 8;
        private final LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Day(LocalDate date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public static /* synthetic */ Day copy$default(Day day, LocalDate localDate, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                localDate = day.date;
            }
            return day.copy(localDate);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final Day copy(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new Day(date);
        }

        public boolean equals(Object other) {
            if (other instanceof Day) {
                return Intrinsics.areEqual(this.date, ((Day) other).date);
            }
            return false;
        }

        public final LocalDate getDate() {
            return this.date;
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        public String toString() {
            return "Day(date=" + this.date + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OffersMap.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$Exclusive;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Exclusive extends GroupedBy {
        public static final int $stable = 0;
        public static final Exclusive INSTANCE = new Exclusive();

        private Exclusive() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Exclusive);
        }

        public int hashCode() {
            return -316166836;
        }

        public String toString() {
            return TodayDashboardMetricsFactory.EXCLUSIVE;
        }
    }

    /* JADX INFO: compiled from: OffersMap.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy$ServiceArea;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupedBy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ServiceArea extends GroupedBy {
        public static final int $stable = 0;
        public static final ServiceArea INSTANCE = new ServiceArea();

        private ServiceArea() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ServiceArea);
        }

        public int hashCode() {
            return 1835377680;
        }

        public String toString() {
            return "ServiceArea";
        }
    }

    private GroupedBy() {
    }

    public /* synthetic */ GroupedBy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
