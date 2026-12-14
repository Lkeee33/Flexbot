package com.amazon.rabbit.android.onroad.markpackagesunscanned;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarkPackagesUnscannedTask.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/markpackagesunscanned/MarkPackagesUnscannedContract;", "", "packageIds", "", "", "workflowKey", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPackageIds", "()Ljava/util/List;", "getWorkflowKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MarkPackagesUnscannedContract {
    private final List<String> packageIds;
    private final String workflowKey;

    public MarkPackagesUnscannedContract(List<String> packageIds, String workflowKey) {
        Intrinsics.checkNotNullParameter(packageIds, "packageIds");
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        this.packageIds = packageIds;
        this.workflowKey = workflowKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarkPackagesUnscannedContract copy$default(MarkPackagesUnscannedContract markPackagesUnscannedContract, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = markPackagesUnscannedContract.packageIds;
        }
        if ((i2 & 2) != 0) {
            str = markPackagesUnscannedContract.workflowKey;
        }
        return markPackagesUnscannedContract.copy(list, str);
    }

    public final List<String> component1() {
        return this.packageIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    public final MarkPackagesUnscannedContract copy(List<String> packageIds, String workflowKey) {
        Intrinsics.checkNotNullParameter(packageIds, "packageIds");
        Intrinsics.checkNotNullParameter(workflowKey, "workflowKey");
        return new MarkPackagesUnscannedContract(packageIds, workflowKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkPackagesUnscannedContract)) {
            return false;
        }
        MarkPackagesUnscannedContract markPackagesUnscannedContract = (MarkPackagesUnscannedContract) other;
        return Intrinsics.areEqual(this.packageIds, markPackagesUnscannedContract.packageIds) && Intrinsics.areEqual(this.workflowKey, markPackagesUnscannedContract.workflowKey);
    }

    public final List<String> getPackageIds() {
        return this.packageIds;
    }

    public final String getWorkflowKey() {
        return this.workflowKey;
    }

    public int hashCode() {
        return this.workflowKey.hashCode() + (this.packageIds.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("MarkPackagesUnscannedContract(packageIds=", ", workflowKey=", this.workflowKey, CrashDetailKeys.CLOSED_PARENTHESIS, this.packageIds);
    }
}
