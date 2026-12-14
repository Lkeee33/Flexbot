package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursSchedule.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "", "ClosedAllDay", "OpenHoursUnknown", "Open", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$ClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$Open;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$OpenHoursUnknown;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BusinessDaySchedule {

    /* JADX INFO: compiled from: BusinessHoursSchedule.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$ClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "<init>", "()V", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClosedAllDay implements BusinessDaySchedule {
        public static final int $stable = 0;
        public static final ClosedAllDay INSTANCE = new ClosedAllDay();

        private ClosedAllDay() {
        }
    }

    /* JADX INFO: compiled from: BusinessHoursSchedule.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$Open;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "intervals", "", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/OpenInterval;", "<init>", "(Ljava/util/List;)V", "getIntervals", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Open implements BusinessDaySchedule {
        public static final int $stable = 8;
        private final List<OpenInterval> intervals;

        public Open(List<OpenInterval> intervals) {
            Intrinsics.checkNotNullParameter(intervals, "intervals");
            this.intervals = intervals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Open copy$default(Open open, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = open.intervals;
            }
            return open.copy(list);
        }

        public final List<OpenInterval> component1() {
            return this.intervals;
        }

        public final Open copy(List<OpenInterval> intervals) {
            Intrinsics.checkNotNullParameter(intervals, "intervals");
            return new Open(intervals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Open) && Intrinsics.areEqual(this.intervals, ((Open) other).intervals);
        }

        public final List<OpenInterval> getIntervals() {
            return this.intervals;
        }

        public int hashCode() {
            return this.intervals.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Open(intervals=", CrashDetailKeys.CLOSED_PARENTHESIS, this.intervals);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursSchedule.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule$OpenHoursUnknown;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessDaySchedule;", "<init>", "()V", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OpenHoursUnknown implements BusinessDaySchedule {
        public static final int $stable = 0;
        public static final OpenHoursUnknown INSTANCE = new OpenHoursUnknown();

        private OpenHoursUnknown() {
        }
    }
}
