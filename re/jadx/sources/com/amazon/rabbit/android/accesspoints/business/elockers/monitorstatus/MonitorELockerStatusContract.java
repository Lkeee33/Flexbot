package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.presenttimeoutdialog.PresentTimeOutDialogContract;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonitorELockerStatusContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusContract;", "", "connectedString", "", "disconnectedString", "disconnectedDialogRes", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;", "openSlotDisconnectedDialogRes", "timeOutDialogRes", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogContract;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogContract;)V", "getConnectedString", "()Ljava/lang/String;", "getDisconnectedString", "getDisconnectedDialogRes", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;", "getOpenSlotDisconnectedDialogRes", "getTimeOutDialogRes", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogContract;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MonitorELockerStatusContract {
    private final String connectedString;
    private final MonitorELockerDialogResources disconnectedDialogRes;
    private final String disconnectedString;
    private final MonitorELockerDialogResources openSlotDisconnectedDialogRes;
    private final PresentTimeOutDialogContract timeOutDialogRes;

    public MonitorELockerStatusContract(String connectedString, String disconnectedString, MonitorELockerDialogResources disconnectedDialogRes, MonitorELockerDialogResources openSlotDisconnectedDialogRes, PresentTimeOutDialogContract timeOutDialogRes) {
        Intrinsics.checkNotNullParameter(connectedString, "connectedString");
        Intrinsics.checkNotNullParameter(disconnectedString, "disconnectedString");
        Intrinsics.checkNotNullParameter(disconnectedDialogRes, "disconnectedDialogRes");
        Intrinsics.checkNotNullParameter(openSlotDisconnectedDialogRes, "openSlotDisconnectedDialogRes");
        Intrinsics.checkNotNullParameter(timeOutDialogRes, "timeOutDialogRes");
        this.connectedString = connectedString;
        this.disconnectedString = disconnectedString;
        this.disconnectedDialogRes = disconnectedDialogRes;
        this.openSlotDisconnectedDialogRes = openSlotDisconnectedDialogRes;
        this.timeOutDialogRes = timeOutDialogRes;
    }

    public static /* synthetic */ MonitorELockerStatusContract copy$default(MonitorELockerStatusContract monitorELockerStatusContract, String str, String str2, MonitorELockerDialogResources monitorELockerDialogResources, MonitorELockerDialogResources monitorELockerDialogResources2, PresentTimeOutDialogContract presentTimeOutDialogContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = monitorELockerStatusContract.connectedString;
        }
        if ((i2 & 2) != 0) {
            str2 = monitorELockerStatusContract.disconnectedString;
        }
        if ((i2 & 4) != 0) {
            monitorELockerDialogResources = monitorELockerStatusContract.disconnectedDialogRes;
        }
        if ((i2 & 8) != 0) {
            monitorELockerDialogResources2 = monitorELockerStatusContract.openSlotDisconnectedDialogRes;
        }
        if ((i2 & 16) != 0) {
            presentTimeOutDialogContract = monitorELockerStatusContract.timeOutDialogRes;
        }
        PresentTimeOutDialogContract presentTimeOutDialogContract2 = presentTimeOutDialogContract;
        MonitorELockerDialogResources monitorELockerDialogResources3 = monitorELockerDialogResources;
        return monitorELockerStatusContract.copy(str, str2, monitorELockerDialogResources3, monitorELockerDialogResources2, presentTimeOutDialogContract2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConnectedString() {
        return this.connectedString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisconnectedString() {
        return this.disconnectedString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MonitorELockerDialogResources getDisconnectedDialogRes() {
        return this.disconnectedDialogRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MonitorELockerDialogResources getOpenSlotDisconnectedDialogRes() {
        return this.openSlotDisconnectedDialogRes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PresentTimeOutDialogContract getTimeOutDialogRes() {
        return this.timeOutDialogRes;
    }

    public final MonitorELockerStatusContract copy(String connectedString, String disconnectedString, MonitorELockerDialogResources disconnectedDialogRes, MonitorELockerDialogResources openSlotDisconnectedDialogRes, PresentTimeOutDialogContract timeOutDialogRes) {
        Intrinsics.checkNotNullParameter(connectedString, "connectedString");
        Intrinsics.checkNotNullParameter(disconnectedString, "disconnectedString");
        Intrinsics.checkNotNullParameter(disconnectedDialogRes, "disconnectedDialogRes");
        Intrinsics.checkNotNullParameter(openSlotDisconnectedDialogRes, "openSlotDisconnectedDialogRes");
        Intrinsics.checkNotNullParameter(timeOutDialogRes, "timeOutDialogRes");
        return new MonitorELockerStatusContract(connectedString, disconnectedString, disconnectedDialogRes, openSlotDisconnectedDialogRes, timeOutDialogRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonitorELockerStatusContract)) {
            return false;
        }
        MonitorELockerStatusContract monitorELockerStatusContract = (MonitorELockerStatusContract) other;
        return Intrinsics.areEqual(this.connectedString, monitorELockerStatusContract.connectedString) && Intrinsics.areEqual(this.disconnectedString, monitorELockerStatusContract.disconnectedString) && Intrinsics.areEqual(this.disconnectedDialogRes, monitorELockerStatusContract.disconnectedDialogRes) && Intrinsics.areEqual(this.openSlotDisconnectedDialogRes, monitorELockerStatusContract.openSlotDisconnectedDialogRes) && Intrinsics.areEqual(this.timeOutDialogRes, monitorELockerStatusContract.timeOutDialogRes);
    }

    public final String getConnectedString() {
        return this.connectedString;
    }

    public final MonitorELockerDialogResources getDisconnectedDialogRes() {
        return this.disconnectedDialogRes;
    }

    public final String getDisconnectedString() {
        return this.disconnectedString;
    }

    public final MonitorELockerDialogResources getOpenSlotDisconnectedDialogRes() {
        return this.openSlotDisconnectedDialogRes;
    }

    public final PresentTimeOutDialogContract getTimeOutDialogRes() {
        return this.timeOutDialogRes;
    }

    public int hashCode() {
        return this.timeOutDialogRes.hashCode() + ((this.openSlotDisconnectedDialogRes.hashCode() + ((this.disconnectedDialogRes.hashCode() + c$$ExternalSyntheticOutline0.m(this.connectedString.hashCode() * 31, 31, this.disconnectedString)) * 31)) * 31);
    }

    public String toString() {
        String str = this.connectedString;
        String str2 = this.disconnectedString;
        MonitorELockerDialogResources monitorELockerDialogResources = this.disconnectedDialogRes;
        MonitorELockerDialogResources monitorELockerDialogResources2 = this.openSlotDisconnectedDialogRes;
        PresentTimeOutDialogContract presentTimeOutDialogContract = this.timeOutDialogRes;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MonitorELockerStatusContract(connectedString=", str, ", disconnectedString=", str2, ", disconnectedDialogRes=");
        sbM.append(monitorELockerDialogResources);
        sbM.append(", openSlotDisconnectedDialogRes=");
        sbM.append(monitorELockerDialogResources2);
        sbM.append(", timeOutDialogRes=");
        sbM.append(presentTimeOutDialogContract);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
