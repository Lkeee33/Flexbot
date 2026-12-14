package com.amazon.rabbit.breaks.view.breaksvisibility;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.breaks.data.itinerary.ItineraryPlannedBreak;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlannedBreaksContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003JB\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\tHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksContract;", "", "plannedBreaks", "", "Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "payrollShiftStartTime", "", "sessionStartTime", "payrollProvider", "", "<init>", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getPlannedBreaks", "()Ljava/util/List;", "getPayrollShiftStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSessionStartTime", "getPayrollProvider", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksContract;", "equals", "", "other", "hashCode", "", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlannedBreaksContract {
    private final String payrollProvider;
    private final Long payrollShiftStartTime;
    private final List<ItineraryPlannedBreak> plannedBreaks;
    private final Long sessionStartTime;

    public PlannedBreaksContract(List<ItineraryPlannedBreak> plannedBreaks, Long l2, Long l3, String str) {
        Intrinsics.checkNotNullParameter(plannedBreaks, "plannedBreaks");
        this.plannedBreaks = plannedBreaks;
        this.payrollShiftStartTime = l2;
        this.sessionStartTime = l3;
        this.payrollProvider = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlannedBreaksContract copy$default(PlannedBreaksContract plannedBreaksContract, List list, Long l2, Long l3, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = plannedBreaksContract.plannedBreaks;
        }
        if ((i2 & 2) != 0) {
            l2 = plannedBreaksContract.payrollShiftStartTime;
        }
        if ((i2 & 4) != 0) {
            l3 = plannedBreaksContract.sessionStartTime;
        }
        if ((i2 & 8) != 0) {
            str = plannedBreaksContract.payrollProvider;
        }
        return plannedBreaksContract.copy(list, l2, l3, str);
    }

    public final List<ItineraryPlannedBreak> component1() {
        return this.plannedBreaks;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPayrollShiftStartTime() {
        return this.payrollShiftStartTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getSessionStartTime() {
        return this.sessionStartTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayrollProvider() {
        return this.payrollProvider;
    }

    public final PlannedBreaksContract copy(List<ItineraryPlannedBreak> plannedBreaks, Long payrollShiftStartTime, Long sessionStartTime, String payrollProvider) {
        Intrinsics.checkNotNullParameter(plannedBreaks, "plannedBreaks");
        return new PlannedBreaksContract(plannedBreaks, payrollShiftStartTime, sessionStartTime, payrollProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlannedBreaksContract)) {
            return false;
        }
        PlannedBreaksContract plannedBreaksContract = (PlannedBreaksContract) other;
        return Intrinsics.areEqual(this.plannedBreaks, plannedBreaksContract.plannedBreaks) && Intrinsics.areEqual(this.payrollShiftStartTime, plannedBreaksContract.payrollShiftStartTime) && Intrinsics.areEqual(this.sessionStartTime, plannedBreaksContract.sessionStartTime) && Intrinsics.areEqual(this.payrollProvider, plannedBreaksContract.payrollProvider);
    }

    public final String getPayrollProvider() {
        return this.payrollProvider;
    }

    public final Long getPayrollShiftStartTime() {
        return this.payrollShiftStartTime;
    }

    public final List<ItineraryPlannedBreak> getPlannedBreaks() {
        return this.plannedBreaks;
    }

    public final Long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public int hashCode() {
        int iHashCode = this.plannedBreaks.hashCode() * 31;
        Long l2 = this.payrollShiftStartTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.sessionStartTime;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.payrollProvider;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PlannedBreaksContract(plannedBreaks=" + this.plannedBreaks + ", payrollShiftStartTime=" + this.payrollShiftStartTime + ", sessionStartTime=" + this.sessionStartTime + ", payrollProvider=" + this.payrollProvider + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
