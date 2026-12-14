package com.amazon.feedback.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/feedback/models/LoopBusinessHourTime;", "", "hours", "", "minutes", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getHours", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinutes", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/feedback/models/LoopBusinessHourTime;", "equals", "", "other", "hashCode", "toString", "", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoopBusinessHourTime {
    private final Integer hours;
    private final Integer minutes;

    /* JADX WARN: Multi-variable type inference failed */
    public LoopBusinessHourTime() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LoopBusinessHourTime(Integer num, Integer num2) {
        this.hours = num;
        this.minutes = num2;
    }

    public /* synthetic */ LoopBusinessHourTime(Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : num, (i2 & 2) != 0 ? 0 : num2);
    }

    public static /* synthetic */ LoopBusinessHourTime copy$default(LoopBusinessHourTime loopBusinessHourTime, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = loopBusinessHourTime.hours;
        }
        if ((i2 & 2) != 0) {
            num2 = loopBusinessHourTime.minutes;
        }
        return loopBusinessHourTime.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMinutes() {
        return this.minutes;
    }

    public final LoopBusinessHourTime copy(Integer hours, Integer minutes) {
        return new LoopBusinessHourTime(hours, minutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoopBusinessHourTime)) {
            return false;
        }
        LoopBusinessHourTime loopBusinessHourTime = (LoopBusinessHourTime) other;
        return Intrinsics.areEqual(this.hours, loopBusinessHourTime.hours) && Intrinsics.areEqual(this.minutes, loopBusinessHourTime.minutes);
    }

    public final Integer getHours() {
        return this.hours;
    }

    public final Integer getMinutes() {
        return this.minutes;
    }

    public int hashCode() {
        Integer num = this.hours;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.minutes;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "LoopBusinessHourTime(hours=" + this.hours + ", minutes=" + this.minutes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
