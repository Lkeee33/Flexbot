package com.amazon.rabbit.android.workload.feedback.util;

import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkloadFeedbackGate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/util/WorkloadFeedbackGateCalendar;", "", Workflow.CALENDAR, "Ljava/util/Calendar;", "<init>", "(Ljava/util/Calendar;)V", "getCalendar", "()Ljava/util/Calendar;", "dayOfYear", "", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkloadFeedbackGateCalendar {
    private final Calendar calendar;

    /* JADX WARN: Multi-variable type inference failed */
    public WorkloadFeedbackGateCalendar() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public WorkloadFeedbackGateCalendar(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this.calendar = calendar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WorkloadFeedbackGateCalendar(Calendar calendar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        }
        this(calendar);
    }

    public final int dayOfYear() {
        return this.calendar.get(6);
    }

    public final Calendar getCalendar() {
        return this.calendar;
    }
}
