package com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToCoreBleContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0019J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleContract;", "", "lockerId", "", "lockerName", "checkInPayload", "", "startInTroubleshoot", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getLockerId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getLockerName$RabbitAndroidAccessPoints_release", "getCheckInPayload$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "getStartInTroubleshoot$RabbitAndroidAccessPoints_release", "()Z", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectToCoreBleContract {
    private final List<String> checkInPayload;
    private final String lockerId;
    private final String lockerName;
    private final boolean startInTroubleshoot;

    public ConnectToCoreBleContract(String lockerId, String lockerName, List<String> checkInPayload, boolean z2) {
        Intrinsics.checkNotNullParameter(lockerId, "lockerId");
        Intrinsics.checkNotNullParameter(lockerName, "lockerName");
        Intrinsics.checkNotNullParameter(checkInPayload, "checkInPayload");
        this.lockerId = lockerId;
        this.lockerName = lockerName;
        this.checkInPayload = checkInPayload;
        this.startInTroubleshoot = z2;
    }

    public /* synthetic */ ConnectToCoreBleContract(String str, String str2, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i2 & 8) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConnectToCoreBleContract copy$default(ConnectToCoreBleContract connectToCoreBleContract, String str, String str2, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = connectToCoreBleContract.lockerId;
        }
        if ((i2 & 2) != 0) {
            str2 = connectToCoreBleContract.lockerName;
        }
        if ((i2 & 4) != 0) {
            list = connectToCoreBleContract.checkInPayload;
        }
        if ((i2 & 8) != 0) {
            z2 = connectToCoreBleContract.startInTroubleshoot;
        }
        return connectToCoreBleContract.copy(str, str2, list, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getLockerId() {
        return this.lockerId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getLockerName() {
        return this.lockerName;
    }

    public final List<String> component3$RabbitAndroidAccessPoints_release() {
        return this.checkInPayload;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final boolean getStartInTroubleshoot() {
        return this.startInTroubleshoot;
    }

    public final ConnectToCoreBleContract copy(String lockerId, String lockerName, List<String> checkInPayload, boolean startInTroubleshoot) {
        Intrinsics.checkNotNullParameter(lockerId, "lockerId");
        Intrinsics.checkNotNullParameter(lockerName, "lockerName");
        Intrinsics.checkNotNullParameter(checkInPayload, "checkInPayload");
        return new ConnectToCoreBleContract(lockerId, lockerName, checkInPayload, startInTroubleshoot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectToCoreBleContract)) {
            return false;
        }
        ConnectToCoreBleContract connectToCoreBleContract = (ConnectToCoreBleContract) other;
        return Intrinsics.areEqual(this.lockerId, connectToCoreBleContract.lockerId) && Intrinsics.areEqual(this.lockerName, connectToCoreBleContract.lockerName) && Intrinsics.areEqual(this.checkInPayload, connectToCoreBleContract.checkInPayload) && this.startInTroubleshoot == connectToCoreBleContract.startInTroubleshoot;
    }

    public final List<String> getCheckInPayload$RabbitAndroidAccessPoints_release() {
        return this.checkInPayload;
    }

    public final String getLockerId$RabbitAndroidAccessPoints_release() {
        return this.lockerId;
    }

    public final String getLockerName$RabbitAndroidAccessPoints_release() {
        return this.lockerName;
    }

    public final boolean getStartInTroubleshoot$RabbitAndroidAccessPoints_release() {
        return this.startInTroubleshoot;
    }

    public int hashCode() {
        return Boolean.hashCode(this.startInTroubleshoot) + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.lockerId.hashCode() * 31, 31, this.lockerName), 31, this.checkInPayload);
    }

    public String toString() {
        String str = this.lockerId;
        String str2 = this.lockerName;
        List<String> list = this.checkInPayload;
        boolean z2 = this.startInTroubleshoot;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ConnectToCoreBleContract(lockerId=", str, ", lockerName=", str2, ", checkInPayload=");
        sbM.append(list);
        sbM.append(", startInTroubleshoot=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
