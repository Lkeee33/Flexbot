package com.amazon.rabbit.vision.model;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TargetFilter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/vision/model/TargetFilter;", "", "<init>", "()V", "StopFilter", "TimeFilter", "Lcom/amazon/rabbit/vision/model/TargetFilter$StopFilter;", "Lcom/amazon/rabbit/vision/model/TargetFilter$TimeFilter;", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TargetFilter {

    /* JADX INFO: compiled from: TargetFilter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/vision/model/TargetFilter$StopFilter;", "Lcom/amazon/rabbit/vision/model/TargetFilter;", "criteria", "", "Lcom/amazon/rabbit/vision/model/StopCriteria;", "matchLogic", "Lcom/amazon/rabbit/vision/model/MatchLogic;", "stopCount", "", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/vision/model/MatchLogic;I)V", "getCriteria", "()Ljava/util/List;", "getMatchLogic", "()Lcom/amazon/rabbit/vision/model/MatchLogic;", "getStopCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopFilter extends TargetFilter {
        private final List<StopCriteria> criteria;
        private final MatchLogic matchLogic;
        private final int stopCount;

        public StopFilter() {
            this(null, null, 0, 7, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopFilter(List<StopCriteria> criteria, MatchLogic matchLogic, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(matchLogic, "matchLogic");
            this.criteria = criteria;
            this.matchLogic = matchLogic;
            this.stopCount = i2;
        }

        public /* synthetic */ StopFilter(List list, MatchLogic matchLogic, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i3 & 2) != 0 ? MatchLogic.AND : matchLogic, (i3 & 4) != 0 ? 1 : i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StopFilter copy$default(StopFilter stopFilter, List list, MatchLogic matchLogic, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = stopFilter.criteria;
            }
            if ((i3 & 2) != 0) {
                matchLogic = stopFilter.matchLogic;
            }
            if ((i3 & 4) != 0) {
                i2 = stopFilter.stopCount;
            }
            return stopFilter.copy(list, matchLogic, i2);
        }

        public final List<StopCriteria> component1() {
            return this.criteria;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MatchLogic getMatchLogic() {
            return this.matchLogic;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStopCount() {
            return this.stopCount;
        }

        public final StopFilter copy(List<StopCriteria> criteria, MatchLogic matchLogic, int stopCount) {
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            Intrinsics.checkNotNullParameter(matchLogic, "matchLogic");
            return new StopFilter(criteria, matchLogic, stopCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopFilter)) {
                return false;
            }
            StopFilter stopFilter = (StopFilter) other;
            return Intrinsics.areEqual(this.criteria, stopFilter.criteria) && this.matchLogic == stopFilter.matchLogic && this.stopCount == stopFilter.stopCount;
        }

        public final List<StopCriteria> getCriteria() {
            return this.criteria;
        }

        public final MatchLogic getMatchLogic() {
            return this.matchLogic;
        }

        public final int getStopCount() {
            return this.stopCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.stopCount) + ((this.matchLogic.hashCode() + (this.criteria.hashCode() * 31)) * 31);
        }

        public String toString() {
            List<StopCriteria> list = this.criteria;
            MatchLogic matchLogic = this.matchLogic;
            int i2 = this.stopCount;
            StringBuilder sb = new StringBuilder("StopFilter(criteria=");
            sb.append(list);
            sb.append(", matchLogic=");
            sb.append(matchLogic);
            sb.append(", stopCount=");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
        }
    }

    /* JADX INFO: compiled from: TargetFilter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/vision/model/TargetFilter$TimeFilter;", "Lcom/amazon/rabbit/vision/model/TargetFilter;", "durationSeconds", "", "<init>", "(J)V", "getDurationSeconds", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimeFilter extends TargetFilter {
        private final long durationSeconds;

        public TimeFilter() {
            this(0L, 1, null);
        }

        public TimeFilter(long j2) {
            super(null);
            this.durationSeconds = j2;
        }

        public /* synthetic */ TimeFilter(long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 15L : j2);
        }

        public static /* synthetic */ TimeFilter copy$default(TimeFilter timeFilter, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = timeFilter.durationSeconds;
            }
            return timeFilter.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDurationSeconds() {
            return this.durationSeconds;
        }

        public final TimeFilter copy(long durationSeconds) {
            return new TimeFilter(durationSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeFilter) && this.durationSeconds == ((TimeFilter) other).durationSeconds;
        }

        public final long getDurationSeconds() {
            return this.durationSeconds;
        }

        public int hashCode() {
            return Long.hashCode(this.durationSeconds);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.durationSeconds, "TimeFilter(durationSeconds=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private TargetFilter() {
    }

    public /* synthetic */ TargetFilter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
