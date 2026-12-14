package com.amazon.rabbit.android.onroad.core.wayfinding;

import android.content.Context;
import android.content.res.Resources;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rds.alert.RDSAlertType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingToastData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u000fHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/LabelAssociationToastData;", "Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingToastData;", "packageCount", "", "<init>", "(I)V", "type", "Lcom/amazon/rds/alert/RDSAlertType;", "getType", "()Lcom/amazon/rds/alert/RDSAlertType;", "autoDismiss", "", "getAutoDismiss", "()Z", "getTitle", "", "context", "Landroid/content/Context;", "getMessage", "getThumbnail", "()Ljava/lang/Integer;", "component1", "copy", "equals", "other", "", "hashCode", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelAssociationToastData implements WayfindingToastData {
    private final boolean autoDismiss;
    private final int packageCount;
    private final RDSAlertType type = RDSAlertType.Informational;

    public LabelAssociationToastData(int i2) {
        this.packageCount = i2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getPackageCount() {
        return this.packageCount;
    }

    public static /* synthetic */ LabelAssociationToastData copy$default(LabelAssociationToastData labelAssociationToastData, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = labelAssociationToastData.packageCount;
        }
        return labelAssociationToastData.copy(i2);
    }

    public final LabelAssociationToastData copy(int packageCount) {
        return new LabelAssociationToastData(packageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LabelAssociationToastData) && this.packageCount == ((LabelAssociationToastData) other).packageCount;
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public boolean getAutoDismiss() {
        return this.autoDismiss;
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int i2 = R.plurals.label_association_toast_message;
        int i3 = this.packageCount;
        return resources.getQuantityString(i2, i3, Integer.valueOf(i3));
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public Integer getThumbnail() {
        return Integer.valueOf(R.drawable.packing_slip);
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public String getTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int i2 = R.plurals.label_association_toast_title;
        int i3 = this.packageCount;
        return resources.getQuantityString(i2, i3, Integer.valueOf(i3));
    }

    @Override // com.amazon.rabbit.android.onroad.core.wayfinding.WayfindingToastData
    public RDSAlertType getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.packageCount);
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.packageCount, "LabelAssociationToastData(packageCount=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
