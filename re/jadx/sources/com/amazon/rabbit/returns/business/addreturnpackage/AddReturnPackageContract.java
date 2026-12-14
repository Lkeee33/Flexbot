package com.amazon.rabbit.returns.business.addreturnpackage;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.ptrsquery.GetTRsByTRIdsError;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddReturnPackageContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageContract;", "", "addPackageError", "Lcom/amazon/rabbit/returns/ptrsquery/GetTRsByTRIdsError;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "<init>", "(Lcom/amazon/rabbit/returns/ptrsquery/GetTRsByTRIdsError;Ljava/util/List;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;)V", "getAddPackageError", "()Lcom/amazon/rabbit/returns/ptrsquery/GetTRsByTRIdsError;", "getReturnableItems", "()Ljava/util/List;", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddReturnPackageContract {
    private final GetTRsByTRIdsError addPackageError;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;

    public AddReturnPackageContract(GetTRsByTRIdsError addPackageError, List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(addPackageError, "addPackageError");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.addPackageError = addPackageError;
        this.returnableItems = returnableItems;
        this.returnsVersion = returnsVersion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddReturnPackageContract copy$default(AddReturnPackageContract addReturnPackageContract, GetTRsByTRIdsError getTRsByTRIdsError, List list, ReturnsVersion returnsVersion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            getTRsByTRIdsError = addReturnPackageContract.addPackageError;
        }
        if ((i2 & 2) != 0) {
            list = addReturnPackageContract.returnableItems;
        }
        if ((i2 & 4) != 0) {
            returnsVersion = addReturnPackageContract.returnsVersion;
        }
        return addReturnPackageContract.copy(getTRsByTRIdsError, list, returnsVersion);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetTRsByTRIdsError getAddPackageError() {
        return this.addPackageError;
    }

    public final List<ReturnablesListItem> component2() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final AddReturnPackageContract copy(GetTRsByTRIdsError addPackageError, List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(addPackageError, "addPackageError");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new AddReturnPackageContract(addPackageError, returnableItems, returnsVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddReturnPackageContract)) {
            return false;
        }
        AddReturnPackageContract addReturnPackageContract = (AddReturnPackageContract) other;
        return this.addPackageError == addReturnPackageContract.addPackageError && Intrinsics.areEqual(this.returnableItems, addReturnPackageContract.returnableItems) && this.returnsVersion == addReturnPackageContract.returnsVersion;
    }

    public final GetTRsByTRIdsError getAddPackageError() {
        return this.addPackageError;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public int hashCode() {
        return this.returnsVersion.hashCode() + B$$ExternalSyntheticOutline0.m(this.addPackageError.hashCode() * 31, 31, this.returnableItems);
    }

    public String toString() {
        return "AddReturnPackageContract(addPackageError=" + this.addPackageError + ", returnableItems=" + this.returnableItems + ", returnsVersion=" + this.returnsVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
