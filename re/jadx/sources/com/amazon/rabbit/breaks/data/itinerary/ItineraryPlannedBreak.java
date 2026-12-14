package com.amazon.rabbit.breaks.data.itinerary;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryPlannedBreak.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\nHÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\t\u00109\u001a\u00020\u000eHÆ\u0003Jp\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010,\"\u0004\b0\u0010.¨\u0006@"}, d2 = {"Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "", "id", "", "transporterId", "minDurationInMillis", "", "plannedStartTime", "actualStartTimeInEpochMillis", "plannedRemindersAt", "", "enforced", "", "type", "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/util/List;ZII)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTransporterId", "setTransporterId", "getMinDurationInMillis", "()J", "setMinDurationInMillis", "(J)V", "getPlannedStartTime", "setPlannedStartTime", "getActualStartTimeInEpochMillis", "()Ljava/lang/Long;", "setActualStartTimeInEpochMillis", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPlannedRemindersAt", "()Ljava/util/List;", "setPlannedRemindersAt", "(Ljava/util/List;)V", "getEnforced", "()Z", "setEnforced", "(Z)V", "getType", "()I", "setType", "(I)V", "getState", "setState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/util/List;ZII)Lcom/amazon/rabbit/breaks/data/itinerary/ItineraryPlannedBreak;", "equals", "other", "hashCode", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryPlannedBreak {

    @SerializedName("actualStartTimeInEpochMillis")
    private Long actualStartTimeInEpochMillis;

    @SerializedName("enforced")
    private boolean enforced;

    @SerializedName("id")
    private String id;

    @SerializedName("minDurationInMillis")
    private long minDurationInMillis;

    @SerializedName("plannedRemindersAtInEpochMillis")
    private List<Long> plannedRemindersAt;

    @SerializedName("plannedStartTimeInEpochMillis")
    private long plannedStartTime;

    @SerializedName("state")
    private int state;

    @SerializedName("transporterId")
    private String transporterId;

    @SerializedName("type")
    private int type;

    public ItineraryPlannedBreak(String id, String transporterId, long j2, long j3, Long l2, List<Long> plannedRemindersAt, boolean z2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(plannedRemindersAt, "plannedRemindersAt");
        this.id = id;
        this.transporterId = transporterId;
        this.minDurationInMillis = j2;
        this.plannedStartTime = j3;
        this.actualStartTimeInEpochMillis = l2;
        this.plannedRemindersAt = plannedRemindersAt;
        this.enforced = z2;
        this.type = i2;
        this.state = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryPlannedBreak copy$default(ItineraryPlannedBreak itineraryPlannedBreak, String str, String str2, long j2, long j3, Long l2, List list, boolean z2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = itineraryPlannedBreak.id;
        }
        if ((i4 & 2) != 0) {
            str2 = itineraryPlannedBreak.transporterId;
        }
        if ((i4 & 4) != 0) {
            j2 = itineraryPlannedBreak.minDurationInMillis;
        }
        if ((i4 & 8) != 0) {
            j3 = itineraryPlannedBreak.plannedStartTime;
        }
        if ((i4 & 16) != 0) {
            l2 = itineraryPlannedBreak.actualStartTimeInEpochMillis;
        }
        if ((i4 & 32) != 0) {
            list = itineraryPlannedBreak.plannedRemindersAt;
        }
        if ((i4 & 64) != 0) {
            z2 = itineraryPlannedBreak.enforced;
        }
        if ((i4 & 128) != 0) {
            i2 = itineraryPlannedBreak.type;
        }
        if ((i4 & 256) != 0) {
            i3 = itineraryPlannedBreak.state;
        }
        int i5 = i3;
        boolean z3 = z2;
        Long l3 = l2;
        long j4 = j3;
        long j5 = j2;
        return itineraryPlannedBreak.copy(str, str2, j5, j4, l3, list, z3, i2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMinDurationInMillis() {
        return this.minDurationInMillis;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPlannedStartTime() {
        return this.plannedStartTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getActualStartTimeInEpochMillis() {
        return this.actualStartTimeInEpochMillis;
    }

    public final List<Long> component6() {
        return this.plannedRemindersAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnforced() {
        return this.enforced;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final ItineraryPlannedBreak copy(String id, String transporterId, long minDurationInMillis, long plannedStartTime, Long actualStartTimeInEpochMillis, List<Long> plannedRemindersAt, boolean enforced, int type, int state) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(plannedRemindersAt, "plannedRemindersAt");
        return new ItineraryPlannedBreak(id, transporterId, minDurationInMillis, plannedStartTime, actualStartTimeInEpochMillis, plannedRemindersAt, enforced, type, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryPlannedBreak)) {
            return false;
        }
        ItineraryPlannedBreak itineraryPlannedBreak = (ItineraryPlannedBreak) other;
        return Intrinsics.areEqual(this.id, itineraryPlannedBreak.id) && Intrinsics.areEqual(this.transporterId, itineraryPlannedBreak.transporterId) && this.minDurationInMillis == itineraryPlannedBreak.minDurationInMillis && this.plannedStartTime == itineraryPlannedBreak.plannedStartTime && Intrinsics.areEqual(this.actualStartTimeInEpochMillis, itineraryPlannedBreak.actualStartTimeInEpochMillis) && Intrinsics.areEqual(this.plannedRemindersAt, itineraryPlannedBreak.plannedRemindersAt) && this.enforced == itineraryPlannedBreak.enforced && this.type == itineraryPlannedBreak.type && this.state == itineraryPlannedBreak.state;
    }

    public final Long getActualStartTimeInEpochMillis() {
        return this.actualStartTimeInEpochMillis;
    }

    public final boolean getEnforced() {
        return this.enforced;
    }

    public final String getId() {
        return this.id;
    }

    public final long getMinDurationInMillis() {
        return this.minDurationInMillis;
    }

    public final List<Long> getPlannedRemindersAt() {
        return this.plannedRemindersAt;
    }

    public final long getPlannedStartTime() {
        return this.plannedStartTime;
    }

    public final int getState() {
        return this.state;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.transporterId), 31, this.minDurationInMillis), 31, this.plannedStartTime);
        Long l2 = this.actualStartTimeInEpochMillis;
        return Integer.hashCode(this.state) + F$$ExternalSyntheticOutline0.m(this.type, J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iM + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.plannedRemindersAt), 31, this.enforced), 31);
    }

    public final void setActualStartTimeInEpochMillis(Long l2) {
        this.actualStartTimeInEpochMillis = l2;
    }

    public final void setEnforced(boolean z2) {
        this.enforced = z2;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setMinDurationInMillis(long j2) {
        this.minDurationInMillis = j2;
    }

    public final void setPlannedRemindersAt(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.plannedRemindersAt = list;
    }

    public final void setPlannedStartTime(long j2) {
        this.plannedStartTime = j2;
    }

    public final void setState(int i2) {
        this.state = i2;
    }

    public final void setTransporterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transporterId = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.transporterId;
        long j2 = this.minDurationInMillis;
        long j3 = this.plannedStartTime;
        Long l2 = this.actualStartTimeInEpochMillis;
        List<Long> list = this.plannedRemindersAt;
        boolean z2 = this.enforced;
        int i2 = this.type;
        int i3 = this.state;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ItineraryPlannedBreak(id=", str, ", transporterId=", str2, ", minDurationInMillis=");
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", plannedStartTime=", ", actualStartTimeInEpochMillis=", sbM);
        sbM.append(l2);
        sbM.append(", plannedRemindersAt=");
        sbM.append(list);
        sbM.append(", enforced=");
        DescriptorProtos$$ExternalSyntheticOutline0.m(i2, ", type=", ", state=", sbM, z2);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sbM);
    }
}
