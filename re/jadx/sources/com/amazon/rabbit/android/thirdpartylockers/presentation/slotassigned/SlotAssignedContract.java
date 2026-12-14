package com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotAssignedContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotassigned/SlotAssignedContract;", "", "prefix", "", "subtitle", "lockerNumber", MadsConstants.DURATION_MS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getPrefix", "()Ljava/lang/String;", "getSubtitle", "getLockerNumber", "getDurationMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SlotAssignedContract {
    public static final long DEFAULT_SPLASH_DURATION_MS = 2000;
    private final long durationMs;
    private final String lockerNumber;
    private final String prefix;
    private final String subtitle;

    public SlotAssignedContract(String prefix, String subtitle, String lockerNumber, long j2) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(lockerNumber, "lockerNumber");
        this.prefix = prefix;
        this.subtitle = subtitle;
        this.lockerNumber = lockerNumber;
        this.durationMs = j2;
    }

    public /* synthetic */ SlotAssignedContract(String str, String str2, String str3, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? 2000L : j2);
    }

    public static /* synthetic */ SlotAssignedContract copy$default(SlotAssignedContract slotAssignedContract, String str, String str2, String str3, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slotAssignedContract.prefix;
        }
        if ((i2 & 2) != 0) {
            str2 = slotAssignedContract.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = slotAssignedContract.lockerNumber;
        }
        if ((i2 & 8) != 0) {
            j2 = slotAssignedContract.durationMs;
        }
        String str4 = str3;
        return slotAssignedContract.copy(str, str2, str4, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLockerNumber() {
        return this.lockerNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    public final SlotAssignedContract copy(String prefix, String subtitle, String lockerNumber, long durationMs) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(lockerNumber, "lockerNumber");
        return new SlotAssignedContract(prefix, subtitle, lockerNumber, durationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotAssignedContract)) {
            return false;
        }
        SlotAssignedContract slotAssignedContract = (SlotAssignedContract) other;
        return Intrinsics.areEqual(this.prefix, slotAssignedContract.prefix) && Intrinsics.areEqual(this.subtitle, slotAssignedContract.subtitle) && Intrinsics.areEqual(this.lockerNumber, slotAssignedContract.lockerNumber) && this.durationMs == slotAssignedContract.durationMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getLockerNumber() {
        return this.lockerNumber;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        return Long.hashCode(this.durationMs) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.prefix.hashCode() * 31, 31, this.subtitle), 31, this.lockerNumber);
    }

    public String toString() {
        String str = this.prefix;
        String str2 = this.subtitle;
        String str3 = this.lockerNumber;
        long j2 = this.durationMs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SlotAssignedContract(prefix=", str, ", subtitle=", str2, ", lockerNumber=");
        Z$$ExternalSyntheticOutline0.m(j2, str3, ", durationMs=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
