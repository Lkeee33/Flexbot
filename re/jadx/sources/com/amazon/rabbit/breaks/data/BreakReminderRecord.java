package com.amazon.rabbit.breaks.data;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BreaksRemindersMap.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/breaks/data/BreakReminderRecord;", "", "plannedBreakId", "", "breakTime", "", "<init>", "(Ljava/lang/String;J)V", "getPlannedBreakId", "()Ljava/lang/String;", "getBreakTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BreakReminderRecord {

    @SerializedName("breakTime")
    private final long breakTime;

    @SerializedName("plannedBreakId")
    private final String plannedBreakId;

    public BreakReminderRecord(String plannedBreakId, long j2) {
        Intrinsics.checkNotNullParameter(plannedBreakId, "plannedBreakId");
        this.plannedBreakId = plannedBreakId;
        this.breakTime = j2;
    }

    public static /* synthetic */ BreakReminderRecord copy$default(BreakReminderRecord breakReminderRecord, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = breakReminderRecord.plannedBreakId;
        }
        if ((i2 & 2) != 0) {
            j2 = breakReminderRecord.breakTime;
        }
        return breakReminderRecord.copy(str, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlannedBreakId() {
        return this.plannedBreakId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBreakTime() {
        return this.breakTime;
    }

    public final BreakReminderRecord copy(String plannedBreakId, long breakTime) {
        Intrinsics.checkNotNullParameter(plannedBreakId, "plannedBreakId");
        return new BreakReminderRecord(plannedBreakId, breakTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakReminderRecord)) {
            return false;
        }
        BreakReminderRecord breakReminderRecord = (BreakReminderRecord) other;
        return Intrinsics.areEqual(this.plannedBreakId, breakReminderRecord.plannedBreakId) && this.breakTime == breakReminderRecord.breakTime;
    }

    public final long getBreakTime() {
        return this.breakTime;
    }

    public final String getPlannedBreakId() {
        return this.plannedBreakId;
    }

    public int hashCode() {
        return Long.hashCode(this.breakTime) + (this.plannedBreakId.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.breakTime, "BreakReminderRecord(plannedBreakId=", this.plannedBreakId, ", breakTime=");
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
