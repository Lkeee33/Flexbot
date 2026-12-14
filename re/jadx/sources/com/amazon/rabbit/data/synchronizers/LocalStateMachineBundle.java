package com.amazon.rabbit.data.synchronizers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalStateMachineBundle.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bHÆ\u0003JU\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR1\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "stateMachineFilePath", "aspectFilePath", "aspectFiles", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getStateMachineName", "()Ljava/lang/String;", "getStateMachineFilePath", "getAspectFilePath", "getAspectFiles", "()Ljava/util/HashMap;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalStateMachineBundle {
    public static final int $stable = 8;
    private final String aspectFilePath;
    private final HashMap<String, String> aspectFiles;
    private final String stateMachineFilePath;
    private final String stateMachineName;

    public LocalStateMachineBundle(String stateMachineName, String str, String str2, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        this.stateMachineName = stateMachineName;
        this.stateMachineFilePath = str;
        this.aspectFilePath = str2;
        this.aspectFiles = map;
    }

    public /* synthetic */ LocalStateMachineBundle(String str, String str2, String str3, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalStateMachineBundle copy$default(LocalStateMachineBundle localStateMachineBundle, String str, String str2, String str3, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localStateMachineBundle.stateMachineName;
        }
        if ((i2 & 2) != 0) {
            str2 = localStateMachineBundle.stateMachineFilePath;
        }
        if ((i2 & 4) != 0) {
            str3 = localStateMachineBundle.aspectFilePath;
        }
        if ((i2 & 8) != 0) {
            map = localStateMachineBundle.aspectFiles;
        }
        return localStateMachineBundle.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStateMachineFilePath() {
        return this.stateMachineFilePath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAspectFilePath() {
        return this.aspectFilePath;
    }

    public final HashMap<String, String> component4() {
        return this.aspectFiles;
    }

    public final LocalStateMachineBundle copy(String stateMachineName, String stateMachineFilePath, String aspectFilePath, HashMap<String, String> aspectFiles) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        return new LocalStateMachineBundle(stateMachineName, stateMachineFilePath, aspectFilePath, aspectFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalStateMachineBundle)) {
            return false;
        }
        LocalStateMachineBundle localStateMachineBundle = (LocalStateMachineBundle) other;
        return Intrinsics.areEqual(this.stateMachineName, localStateMachineBundle.stateMachineName) && Intrinsics.areEqual(this.stateMachineFilePath, localStateMachineBundle.stateMachineFilePath) && Intrinsics.areEqual(this.aspectFilePath, localStateMachineBundle.aspectFilePath) && Intrinsics.areEqual(this.aspectFiles, localStateMachineBundle.aspectFiles);
    }

    public final String getAspectFilePath() {
        return this.aspectFilePath;
    }

    public final HashMap<String, String> getAspectFiles() {
        return this.aspectFiles;
    }

    public final String getStateMachineFilePath() {
        return this.stateMachineFilePath;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public int hashCode() {
        int iHashCode = this.stateMachineName.hashCode() * 31;
        String str = this.stateMachineFilePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aspectFilePath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap<String, String> map = this.aspectFiles;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.stateMachineName;
        String str2 = this.stateMachineFilePath;
        String str3 = this.aspectFilePath;
        HashMap<String, String> map = this.aspectFiles;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LocalStateMachineBundle(stateMachineName=", str, ", stateMachineFilePath=", str2, ", aspectFilePath=");
        sbM.append(str3);
        sbM.append(", aspectFiles=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
