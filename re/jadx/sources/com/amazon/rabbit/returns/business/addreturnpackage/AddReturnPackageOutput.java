package com.amazon.rabbit.returns.business.addreturnpackage;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.instationscan.ScanNextDestination;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddReturnPackageOutput.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/returns/business/addreturnpackage/AddReturnPackageOutput;", "", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "nextDestination", "Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;", OptionalModuleUtils.BARCODE, "", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;Ljava/lang/String;)V", "getReturnableItems", "()Ljava/util/List;", "getNextDestination", "()Lcom/amazon/rabbit/returns/business/instationscan/ScanNextDestination;", "getBarcode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddReturnPackageOutput {
    private final String barcode;
    private final ScanNextDestination nextDestination;
    private final List<ReturnablesListItem> returnableItems;

    public AddReturnPackageOutput(List<ReturnablesListItem> returnableItems, ScanNextDestination nextDestination, String barcode) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        this.returnableItems = returnableItems;
        this.nextDestination = nextDestination;
        this.barcode = barcode;
    }

    public /* synthetic */ AddReturnPackageOutput(List list, ScanNextDestination scanNextDestination, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? ScanNextDestination.GET_TRS_BY_SCANNABLE_ID : scanNextDestination, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddReturnPackageOutput copy$default(AddReturnPackageOutput addReturnPackageOutput, List list, ScanNextDestination scanNextDestination, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = addReturnPackageOutput.returnableItems;
        }
        if ((i2 & 2) != 0) {
            scanNextDestination = addReturnPackageOutput.nextDestination;
        }
        if ((i2 & 4) != 0) {
            str = addReturnPackageOutput.barcode;
        }
        return addReturnPackageOutput.copy(list, scanNextDestination, str);
    }

    public final List<ReturnablesListItem> component1() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScanNextDestination getNextDestination() {
        return this.nextDestination;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBarcode() {
        return this.barcode;
    }

    public final AddReturnPackageOutput copy(List<ReturnablesListItem> returnableItems, ScanNextDestination nextDestination, String barcode) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(nextDestination, "nextDestination");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        return new AddReturnPackageOutput(returnableItems, nextDestination, barcode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddReturnPackageOutput)) {
            return false;
        }
        AddReturnPackageOutput addReturnPackageOutput = (AddReturnPackageOutput) other;
        return Intrinsics.areEqual(this.returnableItems, addReturnPackageOutput.returnableItems) && this.nextDestination == addReturnPackageOutput.nextDestination && Intrinsics.areEqual(this.barcode, addReturnPackageOutput.barcode);
    }

    public final String getBarcode() {
        return this.barcode;
    }

    public final ScanNextDestination getNextDestination() {
        return this.nextDestination;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public int hashCode() {
        return this.barcode.hashCode() + ((this.nextDestination.hashCode() + (this.returnableItems.hashCode() * 31)) * 31);
    }

    public String toString() {
        List<ReturnablesListItem> list = this.returnableItems;
        ScanNextDestination scanNextDestination = this.nextDestination;
        String str = this.barcode;
        StringBuilder sb = new StringBuilder("AddReturnPackageOutput(returnableItems=");
        sb.append(list);
        sb.append(", nextDestination=");
        sb.append(scanNextDestination);
        sb.append(", barcode=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
