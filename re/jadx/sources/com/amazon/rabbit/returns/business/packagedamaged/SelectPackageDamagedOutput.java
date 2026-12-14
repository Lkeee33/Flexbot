package com.amazon.rabbit.returns.business.packagedamaged;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackageDamagedOutput.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagedamaged/SelectPackageDamagedOutput;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "nextDestination", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getReturnableItems", "()Ljava/util/List;", "getNextDestination", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectPackageDamagedOutput {
    private final String nextDestination;
    private final List<ReturnablesListItem> returnableItems;

    public SelectPackageDamagedOutput(List<ReturnablesListItem> returnableItems, String nextDestination) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        this.returnableItems = returnableItems;
        this.nextDestination = nextDestination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectPackageDamagedOutput copy$default(SelectPackageDamagedOutput selectPackageDamagedOutput, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = selectPackageDamagedOutput.returnableItems;
        }
        if ((i2 & 2) != 0) {
            str = selectPackageDamagedOutput.nextDestination;
        }
        return selectPackageDamagedOutput.copy(list, str);
    }

    public final List<ReturnablesListItem> component1() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNextDestination() {
        return this.nextDestination;
    }

    public final SelectPackageDamagedOutput copy(List<ReturnablesListItem> returnableItems, String nextDestination) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        return new SelectPackageDamagedOutput(returnableItems, nextDestination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPackageDamagedOutput)) {
            return false;
        }
        SelectPackageDamagedOutput selectPackageDamagedOutput = (SelectPackageDamagedOutput) other;
        return Intrinsics.areEqual(this.returnableItems, selectPackageDamagedOutput.returnableItems) && Intrinsics.areEqual(this.nextDestination, selectPackageDamagedOutput.nextDestination);
    }

    public final String getNextDestination() {
        return this.nextDestination;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public int hashCode() {
        return this.nextDestination.hashCode() + (this.returnableItems.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("SelectPackageDamagedOutput(returnableItems=", ", nextDestination=", this.nextDestination, CrashDetailKeys.CLOSED_PARENTHESIS, this.returnableItems);
    }
}
