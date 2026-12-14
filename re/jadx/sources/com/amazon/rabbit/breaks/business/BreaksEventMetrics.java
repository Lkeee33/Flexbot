package com.amazon.rabbit.breaks.business;

import com.amazon.rabbit.breaks.data.BreakType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreaksMetricsHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\"#B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015\u0082\u0001\u0002$%¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics;", "", "<init>", "()V", "breakType", "Lcom/amazon/rabbit/breaks/data/BreakType;", "getBreakType", "()Lcom/amazon/rabbit/breaks/data/BreakType;", "setBreakType", "(Lcom/amazon/rabbit/breaks/data/BreakType;)V", "breakExperienceInUse", "Lcom/amazon/rabbit/breaks/business/BreakExperience;", "getBreakExperienceInUse", "()Lcom/amazon/rabbit/breaks/business/BreakExperience;", "setBreakExperienceInUse", "(Lcom/amazon/rabbit/breaks/business/BreakExperience;)V", "breakId", "", "getBreakId", "()Ljava/lang/String;", "setBreakId", "(Ljava/lang/String;)V", "transporterID", "getTransporterID", "setTransporterID", "regionID", "getRegionID", "setRegionID", "sessionStartTime", "getSessionStartTime", "setSessionStartTime", "breakStartTime", "getBreakStartTime", "setBreakStartTime", "StartBreakMetrics", "EndBreakMetrics", "Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics$EndBreakMetrics;", "Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics$StartBreakMetrics;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BreaksEventMetrics {
    private BreakExperience breakExperienceInUse;
    private String breakId;
    private String breakStartTime;
    private BreakType breakType;
    private String regionID;
    private String sessionStartTime;
    private String transporterID;

    /* JADX INFO: compiled from: BreaksMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics$EndBreakMetrics;", "Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics;", "<init>", "()V", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EndBreakMetrics extends BreaksEventMetrics {
        public EndBreakMetrics() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: BreaksMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics$StartBreakMetrics;", "Lcom/amazon/rabbit/breaks/business/BreaksEventMetrics;", "<init>", "()V", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartBreakMetrics extends BreaksEventMetrics {
        public StartBreakMetrics() {
            super(null);
        }
    }

    private BreaksEventMetrics() {
        this.breakType = BreakType.UNKNOWN;
    }

    public /* synthetic */ BreaksEventMetrics(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final BreakExperience getBreakExperienceInUse() {
        return this.breakExperienceInUse;
    }

    public final String getBreakId() {
        return this.breakId;
    }

    public final String getBreakStartTime() {
        return this.breakStartTime;
    }

    public final BreakType getBreakType() {
        return this.breakType;
    }

    public final String getRegionID() {
        return this.regionID;
    }

    public final String getSessionStartTime() {
        return this.sessionStartTime;
    }

    public final String getTransporterID() {
        return this.transporterID;
    }

    public final void setBreakExperienceInUse(BreakExperience breakExperience) {
        this.breakExperienceInUse = breakExperience;
    }

    public final void setBreakId(String str) {
        this.breakId = str;
    }

    public final void setBreakStartTime(String str) {
        this.breakStartTime = str;
    }

    public final void setBreakType(BreakType breakType) {
        Intrinsics.checkNotNullParameter(breakType, "<set-?>");
        this.breakType = breakType;
    }

    public final void setRegionID(String str) {
        this.regionID = str;
    }

    public final void setSessionStartTime(String str) {
        this.sessionStartTime = str;
    }

    public final void setTransporterID(String str) {
        this.transporterID = str;
    }
}
