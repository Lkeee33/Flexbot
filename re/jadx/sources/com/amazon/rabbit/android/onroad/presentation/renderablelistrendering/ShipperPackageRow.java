package com.amazon.rabbit.android.onroad.presentation.renderablelistrendering;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupListRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J:\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/ShipperPackageRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "packageId", "", "packageBarcodeToDisplay", "packageStatusIconRes", "", "searchResultIdentifier", "Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/SearchResultIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/SearchResultIdentifier;)V", "getPackageId", "()Ljava/lang/String;", "getPackageBarcodeToDisplay", "getPackageStatusIconRes", "()Ljava/lang/Integer;", "setPackageStatusIconRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSearchResultIdentifier", "()Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/SearchResultIdentifier;", "setSearchResultIdentifier", "(Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/SearchResultIdentifier;)V", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/SearchResultIdentifier;)Lcom/amazon/rabbit/android/onroad/presentation/renderablelistrendering/ShipperPackageRow;", "equals", "hashCode", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperPackageRow implements TreeNodeValue {
    private final String packageBarcodeToDisplay;
    private final String packageId;
    private Integer packageStatusIconRes;
    private SearchResultIdentifier searchResultIdentifier;

    public ShipperPackageRow(String packageId, String packageBarcodeToDisplay, Integer num, SearchResultIdentifier searchResultIdentifier) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(packageBarcodeToDisplay, "packageBarcodeToDisplay");
        this.packageId = packageId;
        this.packageBarcodeToDisplay = packageBarcodeToDisplay;
        this.packageStatusIconRes = num;
        this.searchResultIdentifier = searchResultIdentifier;
    }

    public /* synthetic */ ShipperPackageRow(String str, String str2, Integer num, SearchResultIdentifier searchResultIdentifier, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : searchResultIdentifier);
    }

    public static /* synthetic */ ShipperPackageRow copy$default(ShipperPackageRow shipperPackageRow, String str, String str2, Integer num, SearchResultIdentifier searchResultIdentifier, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shipperPackageRow.packageId;
        }
        if ((i2 & 2) != 0) {
            str2 = shipperPackageRow.packageBarcodeToDisplay;
        }
        if ((i2 & 4) != 0) {
            num = shipperPackageRow.packageStatusIconRes;
        }
        if ((i2 & 8) != 0) {
            searchResultIdentifier = shipperPackageRow.searchResultIdentifier;
        }
        return shipperPackageRow.copy(str, str2, num, searchResultIdentifier);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageBarcodeToDisplay() {
        return this.packageBarcodeToDisplay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPackageStatusIconRes() {
        return this.packageStatusIconRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SearchResultIdentifier getSearchResultIdentifier() {
        return this.searchResultIdentifier;
    }

    public final ShipperPackageRow copy(String packageId, String packageBarcodeToDisplay, Integer packageStatusIconRes, SearchResultIdentifier searchResultIdentifier) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(packageBarcodeToDisplay, "packageBarcodeToDisplay");
        return new ShipperPackageRow(packageId, packageBarcodeToDisplay, packageStatusIconRes, searchResultIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperPackageRow)) {
            return false;
        }
        ShipperPackageRow shipperPackageRow = (ShipperPackageRow) other;
        return Intrinsics.areEqual(this.packageId, shipperPackageRow.packageId) && Intrinsics.areEqual(this.packageBarcodeToDisplay, shipperPackageRow.packageBarcodeToDisplay) && Intrinsics.areEqual(this.packageStatusIconRes, shipperPackageRow.packageStatusIconRes) && Intrinsics.areEqual(this.searchResultIdentifier, shipperPackageRow.searchResultIdentifier);
    }

    public final String getPackageBarcodeToDisplay() {
        return this.packageBarcodeToDisplay;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final Integer getPackageStatusIconRes() {
        return this.packageStatusIconRes;
    }

    public final SearchResultIdentifier getSearchResultIdentifier() {
        return this.searchResultIdentifier;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.packageId.hashCode() * 31, 31, this.packageBarcodeToDisplay);
        Integer num = this.packageStatusIconRes;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        SearchResultIdentifier searchResultIdentifier = this.searchResultIdentifier;
        return iHashCode + (searchResultIdentifier != null ? searchResultIdentifier.hashCode() : 0);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof ShipperPackageRow) && Intrinsics.areEqual(this.packageId, ((ShipperPackageRow) other).packageId);
    }

    public final void setPackageStatusIconRes(Integer num) {
        this.packageStatusIconRes = num;
    }

    public final void setSearchResultIdentifier(SearchResultIdentifier searchResultIdentifier) {
        this.searchResultIdentifier = searchResultIdentifier;
    }

    public String toString() {
        String str = this.packageId;
        String str2 = this.packageBarcodeToDisplay;
        Integer num = this.packageStatusIconRes;
        SearchResultIdentifier searchResultIdentifier = this.searchResultIdentifier;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ShipperPackageRow(packageId=", str, ", packageBarcodeToDisplay=", str2, ", packageStatusIconRes=");
        sbM.append(num);
        sbM.append(", searchResultIdentifier=");
        sbM.append(searchResultIdentifier);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
