package com.amazon.rabbit.breaks.data.itinerary;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.V$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreakItineraryEnrichment.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014¨\u00069"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/BreakItineraryEnrichment;", "", "transporterId", "", "plannedBreaks", "", "Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "countryStateCode", "durationBetweenRecurringToastRemindersInMillis", "", "skipToastReminderIfLastBreakTakenWithinInMillis", "durationAfterLastBreakToShowModalReminderInMillis", "payrollProvider", "hyperLink", "payrollProviderStartTime", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTransporterId", "()Ljava/lang/String;", "setTransporterId", "(Ljava/lang/String;)V", "getPlannedBreaks", "()Ljava/util/List;", "setPlannedBreaks", "(Ljava/util/List;)V", "getCountryStateCode", "setCountryStateCode", "getDurationBetweenRecurringToastRemindersInMillis", "()J", "setDurationBetweenRecurringToastRemindersInMillis", "(J)V", "getSkipToastReminderIfLastBreakTakenWithinInMillis", "setSkipToastReminderIfLastBreakTakenWithinInMillis", "getDurationAfterLastBreakToShowModalReminderInMillis", "setDurationAfterLastBreakToShowModalReminderInMillis", "getPayrollProvider", "setPayrollProvider", "getHyperLink", "setHyperLink", "getPayrollProviderStartTime", "setPayrollProviderStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BreakItineraryEnrichment {

    @SerializedName("countryStateCode")
    private String countryStateCode;

    @SerializedName("durationAfterLastBreakToShowModalReminderInMillis")
    private long durationAfterLastBreakToShowModalReminderInMillis;

    @SerializedName("durationBetweenRecurringToastRemindersInMillis")
    private long durationBetweenRecurringToastRemindersInMillis;

    @SerializedName("hyperLink")
    private String hyperLink;

    @SerializedName("payrollProvider")
    private String payrollProvider;

    @SerializedName("payrollProviderStartTime")
    private String payrollProviderStartTime;

    @SerializedName("plannedBreaks")
    private List<ItineraryPlannedBreak> plannedBreaks;

    @SerializedName("skipToastReminderIfLastBreakTakenWithinInMillis")
    private long skipToastReminderIfLastBreakTakenWithinInMillis;

    @SerializedName("transporterId")
    private String transporterId;

    public BreakItineraryEnrichment(String transporterId, List<ItineraryPlannedBreak> plannedBreaks, String countryStateCode, long j2, long j3, long j4, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(plannedBreaks, "plannedBreaks");
        Intrinsics.checkNotNullParameter(countryStateCode, "countryStateCode");
        this.transporterId = transporterId;
        this.plannedBreaks = plannedBreaks;
        this.countryStateCode = countryStateCode;
        this.durationBetweenRecurringToastRemindersInMillis = j2;
        this.skipToastReminderIfLastBreakTakenWithinInMillis = j3;
        this.durationAfterLastBreakToShowModalReminderInMillis = j4;
        this.payrollProvider = str;
        this.hyperLink = str2;
        this.payrollProviderStartTime = str3;
    }

    public /* synthetic */ BreakItineraryEnrichment(String str, List list, String str2, long j2, long j3, long j4, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, j2, j3, j4, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BreakItineraryEnrichment copy$default(BreakItineraryEnrichment breakItineraryEnrichment, String str, List list, String str2, long j2, long j3, long j4, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = breakItineraryEnrichment.transporterId;
        }
        if ((i2 & 2) != 0) {
            list = breakItineraryEnrichment.plannedBreaks;
        }
        if ((i2 & 4) != 0) {
            str2 = breakItineraryEnrichment.countryStateCode;
        }
        if ((i2 & 8) != 0) {
            j2 = breakItineraryEnrichment.durationBetweenRecurringToastRemindersInMillis;
        }
        if ((i2 & 16) != 0) {
            j3 = breakItineraryEnrichment.skipToastReminderIfLastBreakTakenWithinInMillis;
        }
        if ((i2 & 32) != 0) {
            j4 = breakItineraryEnrichment.durationAfterLastBreakToShowModalReminderInMillis;
        }
        if ((i2 & 64) != 0) {
            str3 = breakItineraryEnrichment.payrollProvider;
        }
        if ((i2 & 128) != 0) {
            str4 = breakItineraryEnrichment.hyperLink;
        }
        if ((i2 & 256) != 0) {
            str5 = breakItineraryEnrichment.payrollProviderStartTime;
        }
        String str6 = str5;
        String str7 = str3;
        long j5 = j4;
        long j6 = j3;
        long j7 = j2;
        String str8 = str2;
        return breakItineraryEnrichment.copy(str, list, str8, j7, j6, j5, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final List<ItineraryPlannedBreak> component2() {
        return this.plannedBreaks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountryStateCode() {
        return this.countryStateCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationBetweenRecurringToastRemindersInMillis() {
        return this.durationBetweenRecurringToastRemindersInMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSkipToastReminderIfLastBreakTakenWithinInMillis() {
        return this.skipToastReminderIfLastBreakTakenWithinInMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDurationAfterLastBreakToShowModalReminderInMillis() {
        return this.durationAfterLastBreakToShowModalReminderInMillis;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayrollProvider() {
        return this.payrollProvider;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHyperLink() {
        return this.hyperLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPayrollProviderStartTime() {
        return this.payrollProviderStartTime;
    }

    public final BreakItineraryEnrichment copy(String transporterId, List<ItineraryPlannedBreak> plannedBreaks, String countryStateCode, long durationBetweenRecurringToastRemindersInMillis, long skipToastReminderIfLastBreakTakenWithinInMillis, long durationAfterLastBreakToShowModalReminderInMillis, String payrollProvider, String hyperLink, String payrollProviderStartTime) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(plannedBreaks, "plannedBreaks");
        Intrinsics.checkNotNullParameter(countryStateCode, "countryStateCode");
        return new BreakItineraryEnrichment(transporterId, plannedBreaks, countryStateCode, durationBetweenRecurringToastRemindersInMillis, skipToastReminderIfLastBreakTakenWithinInMillis, durationAfterLastBreakToShowModalReminderInMillis, payrollProvider, hyperLink, payrollProviderStartTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakItineraryEnrichment)) {
            return false;
        }
        BreakItineraryEnrichment breakItineraryEnrichment = (BreakItineraryEnrichment) other;
        return Intrinsics.areEqual(this.transporterId, breakItineraryEnrichment.transporterId) && Intrinsics.areEqual(this.plannedBreaks, breakItineraryEnrichment.plannedBreaks) && Intrinsics.areEqual(this.countryStateCode, breakItineraryEnrichment.countryStateCode) && this.durationBetweenRecurringToastRemindersInMillis == breakItineraryEnrichment.durationBetweenRecurringToastRemindersInMillis && this.skipToastReminderIfLastBreakTakenWithinInMillis == breakItineraryEnrichment.skipToastReminderIfLastBreakTakenWithinInMillis && this.durationAfterLastBreakToShowModalReminderInMillis == breakItineraryEnrichment.durationAfterLastBreakToShowModalReminderInMillis && Intrinsics.areEqual(this.payrollProvider, breakItineraryEnrichment.payrollProvider) && Intrinsics.areEqual(this.hyperLink, breakItineraryEnrichment.hyperLink) && Intrinsics.areEqual(this.payrollProviderStartTime, breakItineraryEnrichment.payrollProviderStartTime);
    }

    public final String getCountryStateCode() {
        return this.countryStateCode;
    }

    public final long getDurationAfterLastBreakToShowModalReminderInMillis() {
        return this.durationAfterLastBreakToShowModalReminderInMillis;
    }

    public final long getDurationBetweenRecurringToastRemindersInMillis() {
        return this.durationBetweenRecurringToastRemindersInMillis;
    }

    public final String getHyperLink() {
        return this.hyperLink;
    }

    public final String getPayrollProvider() {
        return this.payrollProvider;
    }

    public final String getPayrollProviderStartTime() {
        return this.payrollProviderStartTime;
    }

    public final List<ItineraryPlannedBreak> getPlannedBreaks() {
        return this.plannedBreaks;
    }

    public final long getSkipToastReminderIfLastBreakTakenWithinInMillis() {
        return this.skipToastReminderIfLastBreakTakenWithinInMillis;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.transporterId.hashCode() * 31, 31, this.plannedBreaks), 31, this.countryStateCode), 31, this.durationBetweenRecurringToastRemindersInMillis), 31, this.skipToastReminderIfLastBreakTakenWithinInMillis), 31, this.durationAfterLastBreakToShowModalReminderInMillis);
        String str = this.payrollProvider;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hyperLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payrollProviderStartTime;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setCountryStateCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryStateCode = str;
    }

    public final void setDurationAfterLastBreakToShowModalReminderInMillis(long j2) {
        this.durationAfterLastBreakToShowModalReminderInMillis = j2;
    }

    public final void setDurationBetweenRecurringToastRemindersInMillis(long j2) {
        this.durationBetweenRecurringToastRemindersInMillis = j2;
    }

    public final void setHyperLink(String str) {
        this.hyperLink = str;
    }

    public final void setPayrollProvider(String str) {
        this.payrollProvider = str;
    }

    public final void setPayrollProviderStartTime(String str) {
        this.payrollProviderStartTime = str;
    }

    public final void setPlannedBreaks(List<ItineraryPlannedBreak> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.plannedBreaks = list;
    }

    public final void setSkipToastReminderIfLastBreakTakenWithinInMillis(long j2) {
        this.skipToastReminderIfLastBreakTakenWithinInMillis = j2;
    }

    public final void setTransporterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transporterId = str;
    }

    public String toString() {
        String str = this.transporterId;
        List<ItineraryPlannedBreak> list = this.plannedBreaks;
        String str2 = this.countryStateCode;
        long j2 = this.durationBetweenRecurringToastRemindersInMillis;
        long j3 = this.skipToastReminderIfLastBreakTakenWithinInMillis;
        long j4 = this.durationAfterLastBreakToShowModalReminderInMillis;
        String str3 = this.payrollProvider;
        String str4 = this.hyperLink;
        String str5 = this.payrollProviderStartTime;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("BreakItineraryEnrichment(transporterId=", str, ", plannedBreaks=", ", countryStateCode=", list);
        Z$$ExternalSyntheticOutline0.m(j2, str2, ", durationBetweenRecurringToastRemindersInMillis=", sbM);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", skipToastReminderIfLastBreakTakenWithinInMillis=", ", durationAfterLastBreakToShowModalReminderInMillis=", sbM);
        CLElement$$ExternalSyntheticOutline0.m(j4, ", payrollProvider=", str3, sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", hyperLink=", str4, ", payrollProviderStartTime=", str5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
