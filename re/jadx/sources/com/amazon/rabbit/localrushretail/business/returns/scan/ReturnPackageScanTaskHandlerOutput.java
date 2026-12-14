package com.amazon.rabbit.localrushretail.business.returns.scan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnPackageScanTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/scan/ReturnPackageScanTaskHandlerOutput;", "", "scanningComplete", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "<init>", "(ZLjava/util/List;)V", "getScanningComplete", "()Z", "getReturnableItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnPackageScanTaskHandlerOutput {
    private final List<ReturnablesListItem> returnableItems;
    private final boolean scanningComplete;

    public ReturnPackageScanTaskHandlerOutput(boolean z2, List<ReturnablesListItem> returnableItems) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        this.scanningComplete = z2;
        this.returnableItems = returnableItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnPackageScanTaskHandlerOutput copy$default(ReturnPackageScanTaskHandlerOutput returnPackageScanTaskHandlerOutput, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = returnPackageScanTaskHandlerOutput.scanningComplete;
        }
        if ((i2 & 2) != 0) {
            list = returnPackageScanTaskHandlerOutput.returnableItems;
        }
        return returnPackageScanTaskHandlerOutput.copy(z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getScanningComplete() {
        return this.scanningComplete;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    public final ReturnPackageScanTaskHandlerOutput copy(boolean scanningComplete, List<ReturnablesListItem> returnableItems) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        return new ReturnPackageScanTaskHandlerOutput(scanningComplete, returnableItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnPackageScanTaskHandlerOutput)) {
            return false;
        }
        ReturnPackageScanTaskHandlerOutput returnPackageScanTaskHandlerOutput = (ReturnPackageScanTaskHandlerOutput) other;
        return this.scanningComplete == returnPackageScanTaskHandlerOutput.scanningComplete && Intrinsics.areEqual(this.returnableItems, returnPackageScanTaskHandlerOutput.returnableItems);
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final boolean getScanningComplete() {
        return this.scanningComplete;
    }

    public int hashCode() {
        return this.returnableItems.hashCode() + (Boolean.hashCode(this.scanningComplete) * 31);
    }

    public String toString() {
        return "ReturnPackageScanTaskHandlerOutput(scanningComplete=" + this.scanningComplete + ", returnableItems=" + this.returnableItems + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
