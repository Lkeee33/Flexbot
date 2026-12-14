package com.amazon.rabbit.returns.business.multiturn;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiTurnConfirmationContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmationContract;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;)V", "getReturnableItems", "()Ljava/util/List;", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MultiTurnConfirmationContract {
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;

    public MultiTurnConfirmationContract(List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        this.returnableItems = returnableItems;
        this.returnsVersion = returnsVersion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiTurnConfirmationContract copy$default(MultiTurnConfirmationContract multiTurnConfirmationContract, List list, ReturnsVersion returnsVersion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = multiTurnConfirmationContract.returnableItems;
        }
        if ((i2 & 2) != 0) {
            returnsVersion = multiTurnConfirmationContract.returnsVersion;
        }
        return multiTurnConfirmationContract.copy(list, returnsVersion);
    }

    public final List<ReturnablesListItem> component1() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final MultiTurnConfirmationContract copy(List<ReturnablesListItem> returnableItems, ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        return new MultiTurnConfirmationContract(returnableItems, returnsVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiTurnConfirmationContract)) {
            return false;
        }
        MultiTurnConfirmationContract multiTurnConfirmationContract = (MultiTurnConfirmationContract) other;
        return Intrinsics.areEqual(this.returnableItems, multiTurnConfirmationContract.returnableItems) && this.returnsVersion == multiTurnConfirmationContract.returnsVersion;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public int hashCode() {
        return this.returnsVersion.hashCode() + (this.returnableItems.hashCode() * 31);
    }

    public String toString() {
        return "MultiTurnConfirmationContract(returnableItems=" + this.returnableItems + ", returnsVersion=" + this.returnsVersion + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
