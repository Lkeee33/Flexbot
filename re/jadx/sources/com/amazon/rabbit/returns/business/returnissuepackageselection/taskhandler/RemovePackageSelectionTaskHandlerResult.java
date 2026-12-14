package com.amazon.rabbit.returns.business.returnissuepackageselection.taskhandler;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnIssuePackageSelectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissuepackageselection/taskhandler/RemovePackageSelectionTaskHandlerResult;", "", "removePackageSelectionIds", "", "", "<init>", "(Ljava/util/List;)V", "getRemovePackageSelectionIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RemovePackageSelectionTaskHandlerResult {
    private final List<String> removePackageSelectionIds;

    public RemovePackageSelectionTaskHandlerResult(List<String> removePackageSelectionIds) {
        Intrinsics.checkNotNullParameter(removePackageSelectionIds, "removePackageSelectionIds");
        this.removePackageSelectionIds = removePackageSelectionIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemovePackageSelectionTaskHandlerResult copy$default(RemovePackageSelectionTaskHandlerResult removePackageSelectionTaskHandlerResult, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = removePackageSelectionTaskHandlerResult.removePackageSelectionIds;
        }
        return removePackageSelectionTaskHandlerResult.copy(list);
    }

    public final List<String> component1() {
        return this.removePackageSelectionIds;
    }

    public final RemovePackageSelectionTaskHandlerResult copy(List<String> removePackageSelectionIds) {
        Intrinsics.checkNotNullParameter(removePackageSelectionIds, "removePackageSelectionIds");
        return new RemovePackageSelectionTaskHandlerResult(removePackageSelectionIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RemovePackageSelectionTaskHandlerResult) && Intrinsics.areEqual(this.removePackageSelectionIds, ((RemovePackageSelectionTaskHandlerResult) other).removePackageSelectionIds);
    }

    public final List<String> getRemovePackageSelectionIds() {
        return this.removePackageSelectionIds;
    }

    public int hashCode() {
        return this.removePackageSelectionIds.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("RemovePackageSelectionTaskHandlerResult(removePackageSelectionIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.removePackageSelectionIds);
    }
}
