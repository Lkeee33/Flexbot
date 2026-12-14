package com.amazon.rabbit.blockextension.extensionoffertoast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionOfferToastInput.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastInput;", "", "workflowStatus", "Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferWorkflowStatusType;", "sessionRefreshResult", "", "<init>", "(Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferWorkflowStatusType;Ljava/lang/String;)V", "getWorkflowStatus", "()Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferWorkflowStatusType;", "getSessionRefreshResult", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionOfferToastInput {
    public static final int $stable = 0;
    private final String sessionRefreshResult;
    private final ExtensionOfferWorkflowStatusType workflowStatus;

    public ExtensionOfferToastInput(ExtensionOfferWorkflowStatusType workflowStatus, String sessionRefreshResult) {
        Intrinsics.checkNotNullParameter(workflowStatus, "workflowStatus");
        Intrinsics.checkNotNullParameter(sessionRefreshResult, "sessionRefreshResult");
        this.workflowStatus = workflowStatus;
        this.sessionRefreshResult = sessionRefreshResult;
    }

    public static /* synthetic */ ExtensionOfferToastInput copy$default(ExtensionOfferToastInput extensionOfferToastInput, ExtensionOfferWorkflowStatusType extensionOfferWorkflowStatusType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            extensionOfferWorkflowStatusType = extensionOfferToastInput.workflowStatus;
        }
        if ((i2 & 2) != 0) {
            str = extensionOfferToastInput.sessionRefreshResult;
        }
        return extensionOfferToastInput.copy(extensionOfferWorkflowStatusType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExtensionOfferWorkflowStatusType getWorkflowStatus() {
        return this.workflowStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionRefreshResult() {
        return this.sessionRefreshResult;
    }

    public final ExtensionOfferToastInput copy(ExtensionOfferWorkflowStatusType workflowStatus, String sessionRefreshResult) {
        Intrinsics.checkNotNullParameter(workflowStatus, "workflowStatus");
        Intrinsics.checkNotNullParameter(sessionRefreshResult, "sessionRefreshResult");
        return new ExtensionOfferToastInput(workflowStatus, sessionRefreshResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionOfferToastInput)) {
            return false;
        }
        ExtensionOfferToastInput extensionOfferToastInput = (ExtensionOfferToastInput) other;
        return this.workflowStatus == extensionOfferToastInput.workflowStatus && Intrinsics.areEqual(this.sessionRefreshResult, extensionOfferToastInput.sessionRefreshResult);
    }

    public final String getSessionRefreshResult() {
        return this.sessionRefreshResult;
    }

    public final ExtensionOfferWorkflowStatusType getWorkflowStatus() {
        return this.workflowStatus;
    }

    public int hashCode() {
        return this.sessionRefreshResult.hashCode() + (this.workflowStatus.hashCode() * 31);
    }

    public String toString() {
        return "ExtensionOfferToastInput(workflowStatus=" + this.workflowStatus + ", sessionRefreshResult=" + this.sessionRefreshResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
