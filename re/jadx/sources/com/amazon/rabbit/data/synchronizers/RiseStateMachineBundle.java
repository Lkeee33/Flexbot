package com.amazon.rabbit.data.synchronizers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RiseStateMachineBundle.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/data/synchronizers/RiseStateMachineBundle;", "", "bundleName", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "aspectDocumentId", "aspectFiles", "Lcom/amazon/rabbit/data/synchronizers/AspectFiles;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/data/synchronizers/AspectFiles;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/data/synchronizers/AspectFiles;)V", "getBundleName", "()Ljava/lang/String;", "getStateMachineName", "getAspectDocumentId", "getAspectFiles", "()Lcom/amazon/rabbit/data/synchronizers/AspectFiles;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RiseStateMachineBundle {
    public static final int $stable = 0;
    private final String aspectDocumentId;
    private final AspectFiles aspectFiles;
    private final String bundleName;
    private final String stateMachineName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RiseStateMachineBundle(String stateMachineName, String str, AspectFiles aspectFiles) {
        this(stateMachineName, stateMachineName, str, aspectFiles);
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
    }

    public /* synthetic */ RiseStateMachineBundle(String str, String str2, AspectFiles aspectFiles, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : aspectFiles);
    }

    public RiseStateMachineBundle(String bundleName, String str, String str2, AspectFiles aspectFiles) {
        Intrinsics.checkNotNullParameter(bundleName, "bundleName");
        this.bundleName = bundleName;
        this.stateMachineName = str;
        this.aspectDocumentId = str2;
        this.aspectFiles = aspectFiles;
    }

    public /* synthetic */ RiseStateMachineBundle(String str, String str2, String str3, AspectFiles aspectFiles, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : aspectFiles);
    }

    public static /* synthetic */ RiseStateMachineBundle copy$default(RiseStateMachineBundle riseStateMachineBundle, String str, String str2, String str3, AspectFiles aspectFiles, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = riseStateMachineBundle.bundleName;
        }
        if ((i2 & 2) != 0) {
            str2 = riseStateMachineBundle.stateMachineName;
        }
        if ((i2 & 4) != 0) {
            str3 = riseStateMachineBundle.aspectDocumentId;
        }
        if ((i2 & 8) != 0) {
            aspectFiles = riseStateMachineBundle.aspectFiles;
        }
        return riseStateMachineBundle.copy(str, str2, str3, aspectFiles);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBundleName() {
        return this.bundleName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAspectDocumentId() {
        return this.aspectDocumentId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AspectFiles getAspectFiles() {
        return this.aspectFiles;
    }

    public final RiseStateMachineBundle copy(String bundleName, String stateMachineName, String aspectDocumentId, AspectFiles aspectFiles) {
        Intrinsics.checkNotNullParameter(bundleName, "bundleName");
        return new RiseStateMachineBundle(bundleName, stateMachineName, aspectDocumentId, aspectFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiseStateMachineBundle)) {
            return false;
        }
        RiseStateMachineBundle riseStateMachineBundle = (RiseStateMachineBundle) other;
        return Intrinsics.areEqual(this.bundleName, riseStateMachineBundle.bundleName) && Intrinsics.areEqual(this.stateMachineName, riseStateMachineBundle.stateMachineName) && Intrinsics.areEqual(this.aspectDocumentId, riseStateMachineBundle.aspectDocumentId) && Intrinsics.areEqual(this.aspectFiles, riseStateMachineBundle.aspectFiles);
    }

    public final String getAspectDocumentId() {
        return this.aspectDocumentId;
    }

    public final AspectFiles getAspectFiles() {
        return this.aspectFiles;
    }

    public final String getBundleName() {
        return this.bundleName;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public int hashCode() {
        int iHashCode = this.bundleName.hashCode() * 31;
        String str = this.stateMachineName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aspectDocumentId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AspectFiles aspectFiles = this.aspectFiles;
        return iHashCode3 + (aspectFiles != null ? aspectFiles.hashCode() : 0);
    }

    public String toString() {
        String str = this.bundleName;
        String str2 = this.stateMachineName;
        String str3 = this.aspectDocumentId;
        AspectFiles aspectFiles = this.aspectFiles;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RiseStateMachineBundle(bundleName=", str, ", stateMachineName=", str2, ", aspectDocumentId=");
        sbM.append(str3);
        sbM.append(", aspectFiles=");
        sbM.append(aspectFiles);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
