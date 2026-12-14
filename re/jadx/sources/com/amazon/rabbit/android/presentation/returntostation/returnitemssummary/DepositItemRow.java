package com.amazon.rabbit.android.presentation.returntostation.returnitemssummary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.list.item.RDSCustomListItem;
import com.amazon.rds.list.item.RDSCustomListItemContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnItemsSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/DepositItemRow;", "Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/NodeRowValue;", "name", "", "count", "", "<init>", "(Ljava/lang/String;I)V", "getName", "()Ljava/lang/String;", "getCount", "()I", "isSameItemAs", "", "other", "", "createCustomView", "Lcom/amazon/rds/list/item/RDSCustomListItem;", "context", "Landroid/content/Context;", "component1", "component2", "copy", "equals", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DepositItemRow extends NodeRowValue {
    public static final int $stable = 0;
    private final int count;
    private final String name;

    public DepositItemRow(String name, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.count = i2;
    }

    public static /* synthetic */ DepositItemRow copy$default(DepositItemRow depositItemRow, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = depositItemRow.name;
        }
        if ((i3 & 2) != 0) {
            i2 = depositItemRow.count;
        }
        return depositItemRow.copy(str, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final DepositItemRow copy(String name, int count) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new DepositItemRow(name, count);
    }

    @Override // com.amazon.rabbit.android.presentation.returntostation.returnitemssummary.NodeRowValue
    public RDSCustomListItem createCustomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.row_deposit_item_without_amount, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.amazon.rds.list.item.RDSCustomListItemContent");
        RDSCustomListItemContent rDSCustomListItemContent = (RDSCustomListItemContent) viewInflate;
        View viewFindViewById = rDSCustomListItemContent.findViewById(R.id.deposit_item_row_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = rDSCustomListItemContent.findViewById(R.id.deposit_item_row_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ((MeridianText) viewFindViewById).setText(this.name);
        ((MeridianText) viewFindViewById2).setText(String.valueOf(this.count));
        return new RDSCustomListItem(rDSCustomListItemContent, null, null, false, false, null, null, null, ErrorCode.TE_GET_TRANSPORTER_DETAILS, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositItemRow)) {
            return false;
        }
        DepositItemRow depositItemRow = (DepositItemRow) other;
        return Intrinsics.areEqual(this.name, depositItemRow.name) && this.count == depositItemRow.count;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Integer.hashCode(this.count) + (this.name.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof DepositItemRow)) {
            return false;
        }
        DepositItemRow depositItemRow = (DepositItemRow) other;
        return Intrinsics.areEqual(this.name, depositItemRow.name) && this.count == depositItemRow.count;
    }

    public String toString() {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.count, "DepositItemRow(name=", this.name, ", count=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
