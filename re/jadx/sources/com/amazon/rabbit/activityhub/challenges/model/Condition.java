package com.amazon.rabbit.activityhub.challenges.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.lapin.utils.DateUtils;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Condition.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/model/Condition;", "", "<init>", "()V", "TimeOfDay", "Lcom/amazon/rabbit/activityhub/challenges/model/Condition$TimeOfDay;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Condition {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Condition.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÂ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/model/Condition$TimeOfDay;", "Lcom/amazon/rabbit/activityhub/challenges/model/Condition;", "type", "Lcom/amazon/rabbit/activityhub/challenges/model/ConditionType;", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "<init>", "(Lcom/amazon/rabbit/activityhub/challenges/model/ConditionType;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/activityhub/challenges/model/ConditionType;", "startDateTime", "Ljava/time/LocalTime;", "getStartDateTime", "()Ljava/time/LocalTime;", "endDateTime", "getEndDateTime", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimeOfDay extends Condition {
        public static final int $stable = 0;
        private final String endTime;
        private final String startTime;
        private final ConditionType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeOfDay(ConditionType type, String startTime, String endTime) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            this.type = type;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final String getEndTime() {
            return this.endTime;
        }

        public static /* synthetic */ TimeOfDay copy$default(TimeOfDay timeOfDay, ConditionType conditionType, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                conditionType = timeOfDay.type;
            }
            if ((i2 & 2) != 0) {
                str = timeOfDay.startTime;
            }
            if ((i2 & 4) != 0) {
                str2 = timeOfDay.endTime;
            }
            return timeOfDay.copy(conditionType, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConditionType getType() {
            return this.type;
        }

        public final TimeOfDay copy(ConditionType type, String startTime, String endTime) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new TimeOfDay(type, startTime, endTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeOfDay)) {
                return false;
            }
            TimeOfDay timeOfDay = (TimeOfDay) other;
            return this.type == timeOfDay.type && Intrinsics.areEqual(this.startTime, timeOfDay.startTime) && Intrinsics.areEqual(this.endTime, timeOfDay.endTime);
        }

        public final LocalTime getEndDateTime() {
            return DateUtils.INSTANCE.parseTime(this.endTime);
        }

        public final LocalTime getStartDateTime() {
            return DateUtils.INSTANCE.parseTime(this.startTime);
        }

        public final ConditionType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.endTime.hashCode() + c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.startTime);
        }

        public String toString() {
            ConditionType conditionType = this.type;
            String str = this.startTime;
            String str2 = this.endTime;
            StringBuilder sb = new StringBuilder("TimeOfDay(type=");
            sb.append(conditionType);
            sb.append(", startTime=");
            sb.append(str);
            sb.append(", endTime=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private Condition() {
    }

    public /* synthetic */ Condition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
