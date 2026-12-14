package com.amazon.rabbit.android.presentation.returntostation.returnitemssummary;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/PackageRow;", "Lcom/amazon/rabbit/android/presentation/returntostation/returnitemssummary/NodeRowValue;", "trId", "", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTrId", "()Ljava/lang/String;", "getDescription", "isSameItemAs", "", "other", "", "createCustomView", "Lcom/amazon/rds/list/item/RDSCustomListItem;", "context", "Landroid/content/Context;", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageRow extends NodeRowValue {
    public static final int $stable = 0;
    private final String description;
    private final String trId;

    public PackageRow(String trId, String description) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(description, "description");
        this.trId = trId;
        this.description = description;
    }

    public static /* synthetic */ PackageRow copy$default(PackageRow packageRow, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packageRow.trId;
        }
        if ((i2 & 2) != 0) {
            str2 = packageRow.description;
        }
        return packageRow.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final PackageRow copy(String trId, String description) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(description, "description");
        return new PackageRow(trId, description);
    }

    @Override // com.amazon.rabbit.android.presentation.returntostation.returnitemssummary.NodeRowValue
    public RDSCustomListItem createCustomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.row_type_package, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.amazon.rds.list.item.RDSCustomListItemContent");
        RDSCustomListItemContent rDSCustomListItemContent = (RDSCustomListItemContent) viewInflate;
        View viewFindViewById = rDSCustomListItemContent.findViewById(R.id.package_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ((MeridianText) viewFindViewById).setText(this.description);
        return new RDSCustomListItem(rDSCustomListItemContent, null, null, false, false, null, null, null, ErrorCode.TE_GET_TRANSPORTER_DETAILS, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageRow)) {
            return false;
        }
        PackageRow packageRow = (PackageRow) other;
        return Intrinsics.areEqual(this.trId, packageRow.trId) && Intrinsics.areEqual(this.description, packageRow.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTrId() {
        return this.trId;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.trId.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof PackageRow) && Intrinsics.areEqual(this.trId, ((PackageRow) other).trId);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PackageRow(trId=", this.trId, ", description=", this.description, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
